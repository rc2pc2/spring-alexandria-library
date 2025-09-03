package org.lessons.java.spring_alexandria_library.controller;

import java.util.List;
import org.lessons.java.spring_alexandria_library.model.Book;
import org.lessons.java.spring_alexandria_library.model.Borrowing;
import org.lessons.java.spring_alexandria_library.repository.BorrowingRepository;
import org.lessons.java.spring_alexandria_library.repository.CategoryRepository;
import org.lessons.java.spring_alexandria_library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;
    
    @Autowired
    private BorrowingRepository borrowingRepository;

    @Autowired
    private CategoryRepository categoryRepository;


    @GetMapping
    public String index(Authentication authentication, Model model) {
        List<Book> books = bookService.findAll();
        model.addAttribute("books", books);
        model.addAttribute("username", authentication.getName());
        return "books/index";
    }

    @GetMapping("/{id}") // * localhost:8080/books/12
    public String show(@PathVariable("id") Integer id, Model model) {
        Book book = bookService.getById(id);
        model.addAttribute("book", book);
        return "books/show";
    }

    @GetMapping("/searchByTitle")
    public String searchByTitle(@RequestParam(name = "title") String title, Model model) {
        List<Book> books = bookService.findByTitle(title);
        model.addAttribute("books", books);
        return "books/index";
    }

    @GetMapping("/searchByTitleOrAuthor")
    public String searchByTitleOrAuthor(@RequestParam(name = "query") String query, Model model) {
        List<Book> books = bookService.findByTitleOrAuthor(query);
        model.addAttribute("books", books);
        return "books/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryRepository.findAll());
        return "books/create";
    }

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("book") Book formBook, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            return "books/create";
        }
        bookService.create(formBook);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("book", bookService.getById(id));
        return "books/edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("book") Book formBook, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            return "books/edit";
        }
        bookService.update(formBook);
        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        Book book = bookService.getById(id);
        
        for (Borrowing borrowingToDelete : book.getBorrowings()) {
            borrowingRepository.delete(borrowingToDelete);
        }

        bookService.delete(book);
        return "redirect:/books";
    }

    @GetMapping("/{id}/borrow")
    public String borrow(@PathVariable Integer id, Model model){
        Borrowing borrowing = new Borrowing();
        borrowing.setBook(bookService.getById(id));
        // ...
        model.addAttribute("borrowing", borrowing);
        return "borrowings/create-or-edit";
    }

}
