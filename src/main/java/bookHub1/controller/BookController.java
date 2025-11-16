/* Author: Naveen */
package bookHub1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import bookHub1.dao.BookDAO;
import bookHub1.entity.Book;

@Controller
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookDAO bookDAO;

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "addBook";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") Book book) {
        bookDAO.addBook(book);
        return "redirect:/book/list";
    }

    @GetMapping("/list")
    public String listBooks(Model model) {
        List<Book> books = bookDAO.getAllBooks();
        model.addAttribute("books", books);
        return "viewBooks";
    }
}
