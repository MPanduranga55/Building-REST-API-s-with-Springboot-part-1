package com.example.goodreads;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class BookController {
    BookService bookservice = new BookService();

    @GetMapping("/books")
    public ArrayList<Book> getBooks() {
        return bookservice.getBooks();
    }

    @GetMapping("/books/{bookId}")
    public Book getBookById(@PathVariable("bookId") int bookId) {
        return bookservice.getBookById(bookId);
    }
}