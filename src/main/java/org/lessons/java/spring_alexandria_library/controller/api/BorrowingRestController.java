package org.lessons.java.spring_alexandria_library.controller.api;

import java.util.List;
import java.util.Optional;

import org.lessons.java.spring_alexandria_library.model.Borrowing;
import org.lessons.java.spring_alexandria_library.service.BorrowingService;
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
@RequestMapping("/api/borrowings")
public class BorrowingRestController {
    
    @Autowired
    private BorrowingService service;

    @GetMapping
    public List<Borrowing> index(){
        List<Borrowing> borrowings = service.findAll();
        return borrowings;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Borrowing> show(@PathVariable Integer id){
        Optional<Borrowing> borrowingAttempt = service.findById(id);

        if (borrowingAttempt.isEmpty()){
            return new ResponseEntity<Borrowing>(HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Borrowing>(borrowingAttempt.get(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Borrowing> store(@Valid @RequestBody Borrowing borrowing){
        return new ResponseEntity<Borrowing>(service.create(borrowing), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Borrowing> update(@Valid @RequestBody Borrowing borrowing, @PathVariable Integer id){

        if (service.findById(id).isEmpty()){
            return new ResponseEntity<Borrowing>(HttpStatus.NOT_FOUND);
        }

        borrowing.setId(id);
        return new ResponseEntity<Borrowing>(service.update(borrowing), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Borrowing> delete(@Valid @PathVariable Integer id){
        if (service.findById(id).isEmpty()){
            return new ResponseEntity<Borrowing>(HttpStatus.NOT_FOUND);
        }

        service.deleteById(id);
        return new ResponseEntity<Borrowing>(HttpStatus.NO_CONTENT);
    }
}
