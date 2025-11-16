
/* Author: Naveen */
package bookHub1.dao;



import java.util.List;
import bookHub1.entity.Book;

public interface BookDAO {
    void addBook(Book book);
    List<Book> getAllBooks();
}