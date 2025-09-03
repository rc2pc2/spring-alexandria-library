package org.lessons.java.spring_alexandria_library.service;

import java.util.List;
import java.util.Optional;

import org.lessons.java.spring_alexandria_library.model.Book;
import org.lessons.java.spring_alexandria_library.model.Borrowing;
import org.lessons.java.spring_alexandria_library.repository.BookRepository;
import org.lessons.java.spring_alexandria_library.repository.BorrowingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BorrowingRepository borrowingRepository;


    public List<Book> findAll(){
        return bookRepository.findAll();
    }

    public List<Book> findAllSortedByTitle(){
        return bookRepository.findAll(Sort.by("title"));
    }

    public List<Book> findAllSortedByAuthor(){
        return bookRepository.findAll(Sort.by("author"));
    }

    public Optional<Book> findById(Integer id){
        return bookRepository.findById(id);
    }

    public Book getById(Integer id){
        // % gestire la casistica in cui non viene trovata la risorsa
        Optional<Book> bookAttempt = bookRepository.findById(id);
        
        if (bookAttempt.isEmpty()){
            // lanciamo una not found con una response entity
        }

        return bookAttempt.get();
    }

    public List<Book> findByTitle(String title){
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> findByTitleOrAuthor(String query){
        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(query, query);
    }

    public Book create(Book book){
        // & aggiornamento solo di alcuni campi a seguito della creazione
        return bookRepository.save(book);
    }

    public Book update(Book book){
        // & aggiornamento solo di altri campi a seguito dell'aggiornamento
        return bookRepository.save(book);
    }

    public void delete(Book book){
        for (Borrowing borrowingToDelete : book.getBorrowings()) {
            borrowingRepository.delete(borrowingToDelete);
        }

        bookRepository.delete(book);
    }

    public void deleteById(Integer id){
        Book book = getById(id);

        for (Borrowing borrowingToDelete : book.getBorrowings()) {
            borrowingRepository.delete(borrowingToDelete);
        }

        bookRepository.delete(book);
    }

    public Boolean existsById(Integer id){
        return bookRepository.existsById(id);
    } 

    public Boolean exists(Book book){
        return existsById(book.getId());
    } 


}
