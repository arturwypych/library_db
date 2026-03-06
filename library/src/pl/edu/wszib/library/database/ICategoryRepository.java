package pl.edu.wszib.library.database;

import pl.edu.wszib.library.model.Category;

import java.util.List;

public interface ICategoryRepository {
    List<Category> getAllCategories();
    void addCategory(String name);
    void editCategory(int id, String newName);
    void deleteCategory(int id);

    void assignCategoryToBook(int bookId, int categoryId);
    void clearCategoriesForBook(int bookId);
}
