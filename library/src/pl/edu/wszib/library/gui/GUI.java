package pl.edu.wszib.library.gui;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pl.edu.wszib.library.model.Book;
import pl.edu.wszib.library.model.Rental;
import pl.edu.wszib.library.model.User;
import pl.edu.wszib.library.model.PopularBook;
import pl.edu.wszib.library.model.ActiveUser;

import java.util.List;
import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class GUI implements IGUI {
    private final Scanner scanner;

    @Override
    public String showMenuAndReadChoose(boolean isAdmin) {
        System.out.println("1. List all books");
        System.out.println("2. Filter books");
        System.out.println("3. Rent book");
        System.out.println("4. Return book");
        System.out.println("5. Show my active rentals");
        System.out.println("6. Show my rental history");
        if(isAdmin) {
            System.out.println("7. Add book");
            System.out.println("8. Edit book");
            System.out.println("9. Delete book");
            System.out.println("10. Library statistics");
            System.out.println("11. Manage categories");
        }

        System.out.println("12. Exit");
        System.out.println();

        return this.scanner.nextLine();
    }

    @Override
    public int readId() {
        System.out.println("ID:");
        return Integer.parseInt(this.scanner.nextLine());
    }

    @Override
    public void showExceptionMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void listBooks(List<Book> books) {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    @Override
    public void listRentals(List<Rental> rentals, boolean showReturnDate) {
        if (rentals.isEmpty()) {
            System.out.println("No rentals found.");
            return;
        }

        System.out.println("Your rentals:");
        for (Rental r : rentals) {
            System.out.print("Rental ID: " + r.getId() +
                    ", Book ID: " + r.getBookId() +
                    ", Rented on: " + r.getRentalDate());

            if (showReturnDate) {
                System.out.println(", Returned on: " +
                        (r.getReturnDate() == null ? "Not returned" : r.getReturnDate()));
            } else {
                System.out.println();
            }
        }
    }



    public String readTitle(boolean allowEmpty) {
        while (true) {
            System.out.println("Enter Title" + (allowEmpty ? " (Enter to skip):" : ":"));
            String input = this.scanner.nextLine().trim();

            if (!input.isEmpty() || allowEmpty) {
                return input;
            }

            System.out.println("Title cannot be empty.");
        }
    }

    public String readAuthor(boolean allowEmpty) {
        while (true) {
            System.out.println("Enter Author" + (allowEmpty ? " (Enter to skip):" : ":"));
            String input = this.scanner.nextLine().trim();

            if (allowEmpty && input.isEmpty()) {
                return "";
            }

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Author cannot be empty.");
        }
    }

    public Integer readYear(boolean allowEmpty) {
        while (true) {
            System.out.println("Enter year of publication" + (allowEmpty ? " (Enter to skip):" : ":"));
            String input = scanner.nextLine().trim();
            if (allowEmpty && input.isEmpty()) {
                return null;
            }

            try {
                Integer year = Integer.parseInt(input);
                if (year > 0) {
                    return year;
                } else {
                    System.out.println("Year must be positive.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public void showStatistics(
            int totalBooks,
            int borrowedBooks,
            List<PopularBook> popularBooks,
            List<ActiveUser> activeUsers
    ) {
        System.out.println("=== Library statistics ===");
        System.out.println("Total books: " + totalBooks);
        System.out.println("Borrowed books: " + borrowedBooks);
        System.out.println();

        System.out.println("Most popular books:");
        for (PopularBook pb : popularBooks) {
            System.out.println("Book ID: " + pb.bookId() + ", Times rented: " + pb.times());
        }
        System.out.println();

        System.out.println("Most active users:");
        for (ActiveUser au : activeUsers) {
            System.out.println("User ID: " + au.userId() + ", Rentals: " + au.times());
        }
        System.out.println("==========================");
    }

    @Override
    public String readYesNo() {
        return scanner.nextLine().trim().toLowerCase();
    }

    public boolean askIfFilterByCategory() {
        System.out.println("Show:");
        System.out.println("1. All books");
        System.out.println("2. Books from a specific category");
        String choice = scanner.nextLine().trim();
        return choice.equals("2");
    }

    public String searchBooks() {
        System.out.println("Enter search value:");
        return this.scanner.nextLine().toLowerCase();
    }

    @Override
    public void showRentSuccessMessage(boolean success) {
        System.out.println(
                success ?
                        "Book rented successfully." :
                        "Cannot rent the book.");
    }

    @Override
    public void showWrongOptionMessage() {
        System.out.println("Wrong option. Please try again.");
    }

    @Override
    public void showReturnMessage(boolean success) {
        System.out.println(
                success ?
                        "Book returned successfully." :
                        "Cannot return the book.");
    }

    @Override
    public String showCategoryMenu() {
        System.out.println("=== Category management ===");
        System.out.println("1. List categories");
        System.out.println("2. Add category");
        System.out.println("3. Edit category");
        System.out.println("4. Delete category");
        System.out.println("5. Back");
        return scanner.nextLine().trim();
    }

    @Override
    public String readCategoryName(boolean allowEmpty) {
        while (true) {
            System.out.println("Enter category name" + (allowEmpty ? " (Enter to skip):" : ":"));
            String input = scanner.nextLine().trim();

            if (!input.isEmpty() || allowEmpty) {
                return input;
            }

            System.out.println("Category name cannot be empty.");
        }
    }

    @Override
    public User readLoginAndPassword() {
        System.out.println("Login: ");
        String login = this.scanner.nextLine();
        System.out.println("Password: ");
        String password = this.scanner.nextLine();

        // Zwracamy obiekt User z loginem i hasłem
        return new User(login, password);
    }
}
