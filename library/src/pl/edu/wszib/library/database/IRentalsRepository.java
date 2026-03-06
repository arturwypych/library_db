package pl.edu.wszib.library.database;

import pl.edu.wszib.library.model.ActiveUser;
import pl.edu.wszib.library.model.PopularBook;
import pl.edu.wszib.library.model.Rental;
import java.util.List;

public interface IRentalsRepository {
    void rentBook(int userId, int bookId);
    void returnBook(int rentalId);
    List<Rental> getUserActiveRentals(int userId);
    List<Rental> getUserRentalHistory(int userId);
    List<PopularBook> getMostPopularBooks(int limit);
    List<ActiveUser> getMostActiveUsers(int limit);

}
