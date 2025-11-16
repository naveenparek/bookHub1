/* Author: Naveen */
package bookHub1.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import bookHub1.entity.Book;

@Repository
@Transactional
public class BookDAOImpl implements BookDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void addBook(Book book) {
        sessionFactory.getCurrentSession().save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return sessionFactory.getCurrentSession()
                             .createQuery("from Book", Book.class)
                             .getResultList();
    }
}
