package pl.edu.wszib.library.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Rental {
    private int id;
    private int userId;
    private int bookId;
    private LocalDate rentalDate;
    private LocalDate returnDate; // null = aktywne wypożyczenie
}
