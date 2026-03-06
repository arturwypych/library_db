package pl.edu.wszib.library.gui;

import pl.edu.wszib.library.model.Book;
import pl.edu.wszib.library.model.Rental;
import pl.edu.wszib.library.model.User;
import pl.edu.wszib.library.model.PopularBook;
import pl.edu.wszib.library.model.ActiveUser;

import java.util.List;

public interface IGUI {
    String showMenuAndReadChoose(boolean isAdmin);
    int readId();
    String searchBooks();
    void listRentals(List<Rental> rentals, boolean showReturnDate);
    String readTitle(boolean allowEmpty);
    String readAuthor(boolean allowEmpty);
    Integer readYear(boolean allowEmpty);
    void listBooks(List<Book> books);
    void showRentSuccessMessage(boolean success);
    void showWrongOptionMessage();
    void showReturnMessage(boolean success);

    String showCategoryMenu();

    String readCategoryName(boolean allowEmpty);

    User readLoginAndPassword();
    void showExceptionMessage(String message);
    public boolean askIfFilterByCategory();
    void showStatistics(int totalBooks, int borrowedBooks, List<PopularBook> popularBooks, List<ActiveUser> activeUsers);

    String readYesNo();
}
