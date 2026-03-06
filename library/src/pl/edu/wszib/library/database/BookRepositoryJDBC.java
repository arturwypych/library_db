package pl.edu.wszib.library.database;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pl.edu.wszib.library.exceptions.BookDoesNotExistException;
import pl.edu.wszib.library.exceptions.CanNotRentBookException;
import pl.edu.wszib.library.exceptions.CannotDeleteBookException;
import pl.edu.wszib.library.model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class BookRepositoryJDBC implements IBookRepository {
    private final IRentalsRepository rentalsRepository;
    private final Connection connection;

    @Override
    public List<Book> getBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books ORDER BY id";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                books.add(mapRow(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return books;
    }

    @Override
    public List<Book> searchBooks(String phrase) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE LOWER(title) LIKE ? OR LOWER(author) LIKE ? ORDER BY id";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, "%" + phrase.toLowerCase() + "%");
            ps.setString(2, "%" + phrase.toLowerCase() + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    books.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return books;
    }

    @Override
    public int addBook(String title, String author, Integer year) {
        String sql = "INSERT INTO books (title, author, year, available) VALUES (?, ?, ?, true) RETURNING id";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, year);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            } else {
                throw new RuntimeException("Failed to retrieve inserted book ID");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void editBook(Book oldBook, String newTitle, String newAuthor, Integer newYear) {
        String sql = "UPDATE books SET title = ?, author = ?, year = ? WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, newTitle.isEmpty() ? oldBook.getTitle() : newTitle);
            ps.setString(2, newAuthor.isEmpty() ? oldBook.getAuthor() : newAuthor);
            ps.setInt(3, newYear == null ? oldBook.getYear() : newYear);
            ps.setInt(4, oldBook.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }



    @Override
    public void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new CannotDeleteBookException();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void rentBook(int bookId, int userId) {
        // 1. Pobierz książkę
        Book book = findBookById(bookId);

        if (!book.isAvailable()) {
            throw new CanNotRentBookException();
        }

        // 2. Zapisz wypożyczenie
        rentalsRepository.rentBook(userId, bookId);

        // 3. Zaktualizuj status książki
        String sql = "UPDATE books SET available = false WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void returnBook(int bookId) {
        String sql = "UPDATE books SET available = true WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int countAllBooks() {
        String sql = "SELECT COUNT(*) FROM books";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int countBorrowedBooks() {
        String sql = "SELECT COUNT(*) FROM books WHERE available = false";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Book> getBooksByCategory(int categoryId) {
        String sql = """
        SELECT b.id, b.title, b.author, b.year, b.available
        FROM books b
        JOIN book_categories bc ON b.id = bc.book_id
        WHERE bc.category_id = ?
        ORDER BY b.title
    """;

        List<Book> books = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    books.add(new Book(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getInt("year"),
                            rs.getBoolean("available")
                    ));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return books;
    }
    @Override
    public Book findBookById(int id) {
        String sql = "SELECT * FROM books WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                } else {
                    throw new BookDoesNotExistException();
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Book mapRow(ResultSet rs) throws SQLException {
        return new Book(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("author"),
                rs.getInt("year"),
                rs.getBoolean("available")
        );
    }
}
