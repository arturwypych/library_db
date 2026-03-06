package pl.edu.wszib.library.core;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pl.edu.wszib.library.authentication.IAuthenticator;
import pl.edu.wszib.library.database.IBookRepository;
import pl.edu.wszib.library.database.ICategoryRepository;
import pl.edu.wszib.library.database.IRentalsRepository;
import pl.edu.wszib.library.database.IUserRepository;
import pl.edu.wszib.library.exceptions.BookDoesNotExistException;
import pl.edu.wszib.library.exceptions.CanNotRentBookException;
import pl.edu.wszib.library.exceptions.CannotDeleteBookException;
import pl.edu.wszib.library.gui.IGUI;
import pl.edu.wszib.library.model.Book;
import pl.edu.wszib.library.model.Rental;
import pl.edu.wszib.library.model.User;
import pl.edu.wszib.library.model.PopularBook;
import pl.edu.wszib.library.model.ActiveUser;

import java.util.List;

@Component
@RequiredArgsConstructor
public class Core implements ICore{
    private final IBookRepository bookRepository;
    private final IGUI gui;
    private final IAuthenticator authenticator;
    private final IRentalsRepository rentalsRepository;
    private final IUserRepository userRepository;
    private final ICategoryRepository categoryRepository;

    @Override
    public void run() {

        User tempUser = gui.readLoginAndPassword();

        User user = authenticator.getUserRepository().findUserByLogin(tempUser.getLogin());
        if (user == null) {
            System.out.println("Niepoprawny login.");
            return;
        }

        boolean isAuthenticated = authenticator.authenticate(
                tempUser.getLogin(),
                tempUser.getPassword()
        );

        if (!isAuthenticated) {
            System.out.println("Niepoprawne hasło.");
            return;
        }

        boolean isAdmin = user.getRole().equalsIgnoreCase("ADMIN");

        while (true) {
            String choice = gui.showMenuAndReadChoose(isAdmin);

            switch (choice) {
                case "1":
                    System.out.println("=== List books ===");

                    boolean filter = gui.askIfFilterByCategory();

                    if (!filter) {
                        gui.listBooks(bookRepository.getBooks());
                    } else {
                        var categories = categoryRepository.getAllCategories();
                        System.out.println("Available categories:");
                        for (var c : categories) {
                            System.out.println(c.id() + ". " + c.name());
                        }

                        System.out.println("Enter category ID:");
                        int categoryId = gui.readId();

                        var books = bookRepository.getBooksByCategory(categoryId);
                        gui.listBooks(books);
                    }
                    break;

                case "2":
                    gui.listBooks(bookRepository.searchBooks(gui.searchBooks()));
                    break;

                case "3":
                    try {
                        int bookId = gui.readId();
                        int userId = user.getId();
                        bookRepository.rentBook(bookId, userId);
                        gui.showRentSuccessMessage(true);
                    } catch (CanNotRentBookException e) {
                        gui.showRentSuccessMessage(false);
                    }
                    break;

                case "4":
                    try {
                        int rentalId = gui.readId();
                        Rental rental = rentalsRepository
                                .getUserActiveRentals(user.getId())
                                .stream()
                                .filter(r -> r.getId() == rentalId)
                                .findFirst()
                                .orElse(null);

                        if (rental == null) {
                            gui.showExceptionMessage("Active rental not found.");
                            break;
                        }

                        rentalsRepository.returnBook(rentalId);
                        bookRepository.returnBook(rental.getBookId());

                        gui.showReturnMessage(true);

                    } catch (Exception e) {
                        gui.showReturnMessage(false);
                    }
                    break;

                case "5":
                    gui.listRentals(
                            rentalsRepository.getUserActiveRentals(user.getId()),
                            false
                    );
                    break;

                case "6":
                    gui.listRentals(
                            rentalsRepository.getUserRentalHistory(user.getId()),
                            true
                    );
                    break;

                case "7":
                    if (isAdmin) {
                        System.out.println("=== Add new book ===");

                        String title = gui.readTitle(false);
                        String author = gui.readAuthor(false);
                        Integer year = gui.readYear(false);

                        int bookId = bookRepository.addBook(title, author, year);

                        var categories = categoryRepository.getAllCategories();
                        System.out.println("Available categories:");
                        for (var c : categories) {
                            System.out.println(c.id() + ". " + c.name());
                        }

                        System.out.println("Enter category ID to assign:");
                        int categoryId = gui.readId();

                        categoryRepository.assignCategoryToBook(bookId, categoryId);

                        System.out.println("Book added and category assigned successfully.");
                    } else {
                        gui.showWrongOptionMessage();
                    }
                    break;

                case "8":
                    if (isAdmin) {
                        System.out.println("=== Edit book ===");

                        System.out.println("Enter ID of the book to edit:");
                        int id = gui.readId();

                        Book oldBook = bookRepository.findBookById(id);
                        if (oldBook == null) {
                            System.out.println("Book not found.");
                            break;
                        }

                        String newTitle = gui.readTitle(true);
                        String newAuthor = gui.readAuthor(true);
                        Integer newYear = gui.readYear(true);

                        bookRepository.editBook(oldBook, newTitle, newAuthor, newYear);

                        System.out.println("Do you want to change the category? (y/n)");
                        String answer = gui.readYesNo();


                        if (answer.equals("y")) {
                            categoryRepository.clearCategoriesForBook(id);

                            var categories = categoryRepository.getAllCategories();
                            System.out.println("Available categories:");
                            for (var c : categories) {
                                System.out.println(c.id() + ". " + c.name());
                            }

                            System.out.println("Enter new category ID:");
                            int categoryId = gui.readId();

                            categoryRepository.assignCategoryToBook(id, categoryId);

                            System.out.println("Category updated.");
                        }

                        System.out.println("Book updated successfully.");
                    } else {
                        gui.showWrongOptionMessage();
                    }
                    break;


                case "9":
                    if (isAdmin) {
                        try {
                            bookRepository.deleteBook(gui.readId());
                        } catch (CannotDeleteBookException e) {
                            gui.showExceptionMessage("Book does not exist.");
                        }
                    } else {
                        gui.showWrongOptionMessage();
                    }
                    break;

                case "10":
                    if (isAdmin) {
                        int totalBooks = bookRepository.countAllBooks();
                        int borrowedBooks = bookRepository.countBorrowedBooks();
                        List<PopularBook> popularBooks = rentalsRepository.getMostPopularBooks(5);
                        List<ActiveUser> activeUsers = rentalsRepository.getMostActiveUsers(5);

                        gui.showStatistics(totalBooks, borrowedBooks, popularBooks, activeUsers);
                    } else {
                        gui.showWrongOptionMessage();
                    }
                    break;

                case "11":
                    if (!isAdmin) {
                        gui.showWrongOptionMessage();
                        break;
                    }

                    boolean back = false;

                    while (!back) {
                        String choice_submenu = gui.showCategoryMenu();

                        switch (choice_submenu) {
                            case "1":
                                var categories = categoryRepository.getAllCategories();
                                System.out.println("=== Categories ===");
                                for (var c : categories) {
                                    System.out.println(c.id() + ". " + c.name());
                                }
                                break;

                            case "2":
                                String name = gui.readCategoryName(false);
                                categoryRepository.addCategory(name);
                                System.out.println("Category added.");
                                break;

                            case "3":
                                System.out.println("Enter category ID to edit:");
                                int editId = gui.readId();

                                String newName = gui.readCategoryName(false);
                                categoryRepository.editCategory(editId, newName);

                                System.out.println("Category updated.");
                                break;

                            case "4":
                                System.out.println("Enter category ID to delete:");
                                int deleteId = gui.readId();

                                categoryRepository.deleteCategory(deleteId);
                                System.out.println("Category deleted.");
                                break;

                            case "5":
                                back = true;
                                break;

                            default:
                                gui.showWrongOptionMessage();
                        }
                    }
                    break;
                case "12":
                    return;

                default:
                    if (!choice.isEmpty())
                        gui.showWrongOptionMessage();
                    break;
            }
        }
    }



}
