package com.mito.books.mito_books.controller;

import com.mito.books.mito_books.model.Book;
import com.mito.books.mito_books.repository.BookRepository;
import com.mito.books.mito_books.service.BookService;
import com.sun.jdi.BooleanValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/books")
public class BookController {

    @Autowired
    BookService service;

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(){
        List<Book> list = service.getAllBooks();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable("id") Integer id){
        Book book = service.getBookById(id);

        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<Book> saveBook(@RequestBody Book book){
        Book newBook = service.saveBook(book);

        return ResponseEntity.status(HttpStatus.CREATED).body(newBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Integer id, @RequestBody Book book){
        Book newBook = service.updateBook(id, book);

        return ResponseEntity.ok(newBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable("id") Integer id){
        service.deleteBook(id);

        return ResponseEntity.noContent().build();
    }

}
