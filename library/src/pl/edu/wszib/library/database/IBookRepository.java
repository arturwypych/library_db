package pl.edu.wszib.library.database;

import pl.edu.wszib.library.model.Book;

import java.util.List;

public interface IBookRepository {
    List<Book> getBooks();
    List<Book> searchBooks(String phrase);
    int addBook(String title, String author, Integer year);
    void editBook(Book oldBook, String newTitle, String newAuthor, Integer newYear);
    void deleteBook(int id);
    void rentBook(int bookId, int userId);
    void returnBook(int rentalId);
    Book findBookById(int id);
    int countAllBooks();
    int countBorrowedBooks();
    public List<Book> getBooksByCategory(int categoryId);
}

