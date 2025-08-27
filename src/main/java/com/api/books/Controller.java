package com.api.books;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Controller {
    @Autowired
    private BookService bookService;

    @GetMapping("/Books")
    public List<Book> getBooks(){
        return bookService.getAllBooks();
    }

    @GetMapping("/Books/{id}")
    public Book getBooksById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    @PostMapping("/books")
    public Book createBook(@ModelAttribute Book book) {
        return bookService.createBook(book);
    }

    @PutMapping("/books/{id}")
    public Book updateBook(@PathVariable int id, @ModelAttribute Book book) {
        return bookService.createBook(book);
    }

    @DeleteMapping("/book")
    public void deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
    }

}
