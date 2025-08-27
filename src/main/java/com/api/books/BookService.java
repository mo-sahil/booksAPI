package com.api.books;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class BookService {
    private List<Book> books;

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
    public Book updateBook(Book book) {
        for (Book value : books) {
            if (book.getId() == value.getId()) {
                value.setTitle(book.getTitle());
                value.setAuthor(book.getAuthor());
                value.setYear(book.getYear());
                break;
            }
        }
        
        return book;
    }
    
    public Book createBook(Book book) {
        books.add(book);
        return book;
    }

    public void deleteBook(int id) {
        for(int i = 0; i<books.size(); i++) {
            if(id == books.get(i).getId()) {
                books.remove(i);
                break;
            }
        }
    }
}