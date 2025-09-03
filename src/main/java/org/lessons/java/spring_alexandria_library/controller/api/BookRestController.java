package org.lessons.java.spring_alexandria_library.controller.api;

import java.util.List;
import java.util.Optional;

import org.lessons.java.spring_alexandria_library.model.Book;
import org.lessons.java.spring_alexandria_library.model.Category;
import org.lessons.java.spring_alexandria_library.service.BookService;
import org.lessons.java.spring_alexandria_library.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("/api/books")
public class BookRestController {
    
    @Autowired
    private BookService service;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public List<Book> index(){
        List<Book> books = service.findAll();
        return books;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> show(@PathVariable Integer id){
        Optional<Book> bookAttempt = service.findById(id);

        if (bookAttempt.isEmpty()){
            return new ResponseEntity<Book>(HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Book>(bookAttempt.get(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Book> store(@Valid @RequestBody Book book){
        if (book.getCategories() != null && !book.getCategories().isEmpty()){
            for (Category category : book.getCategories()) {
                if (category.getId() != null){
                    Optional<Category> categoryAttempt = categoryService.findById(category.getId());
                    if (categoryAttempt.isEmpty()){
                        categoryService.create(category);
                    } else {
                        category = categoryAttempt.get();
                    }
                } else {
                    categoryService.create(category);
                }
            }
        }
        return new ResponseEntity<Book>(service.create(book), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@Valid @RequestBody Book book, @PathVariable Integer id){

        if (service.findById(id).isEmpty()){
            return new ResponseEntity<Book>(HttpStatus.NOT_FOUND);
        }

        book.setId(id);
        return new ResponseEntity<Book>(service.update(book), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Book> delete(@Valid @PathVariable Integer id){
        if (service.findById(id).isEmpty()){
            return new ResponseEntity<Book>(HttpStatus.NOT_FOUND);
        }

        service.deleteById(id);
        return new ResponseEntity<Book>(HttpStatus.OK);
    }
}
