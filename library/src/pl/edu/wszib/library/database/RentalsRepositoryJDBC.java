package pl.edu.wszib.library.database;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pl.edu.wszib.library.model.ActiveUser;
import pl.edu.wszib.library.model.PopularBook;
import pl.edu.wszib.library.model.Rental;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class RentalsRepositoryJDBC implements IRentalsRepository {

    private final Connection connection;

    @Override
    public void rentBook(int userId, int bookId) {
        String sql = "INSERT INTO rentals (user_id, book_id, rental_date) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, bookId);
            ps.setDate(3, Date.valueOf(LocalDate.now()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void returnBook(int rentalId) {
        String sql = "UPDATE rentals SET return_date = ? WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(LocalDate.now()));
            ps.setInt(2, rentalId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<PopularBook> getMostPopularBooks(int limit) {
        String sql = """
        SELECT book_id, COUNT(*) AS times
        FROM rentals
        GROUP BY book_id
        ORDER BY times DESC
        LIMIT ?
    """;

        List<PopularBook> result = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(new PopularBook(
                            rs.getInt("book_id"),
                            rs.getInt("times")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
    @Override
    public List<ActiveUser> getMostActiveUsers(int limit) {
        String sql = """
        SELECT user_id, COUNT(*) AS times
        FROM rentals
        GROUP BY user_id
        ORDER BY times DESC
        LIMIT ?
    """;

        List<ActiveUser> result = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(new ActiveUser(
                            rs.getInt("user_id"),
                            rs.getInt("times")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    @Override
    public List<Rental> getUserActiveRentals(int userId) {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT * FROM rentals WHERE user_id = ? AND return_date IS NULL ORDER BY rental_date DESC";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rentals.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return rentals;
    }

    @Override
    public List<Rental> getUserRentalHistory(int userId) {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT * FROM rentals WHERE user_id = ? ORDER BY rental_date DESC";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rentals.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return rentals;
    }

    private Rental mapRow(ResultSet rs) throws SQLException {
        Date returnDate = rs.getDate("return_date");

        return new Rental(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getInt("book_id"),
                rs.getDate("rental_date").toLocalDate(),
                returnDate != null ? returnDate.toLocalDate() : null
        );
    }
}
