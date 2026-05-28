package com.example.it211_session12_bai1.service;

import com.example.it211_session12_bai1.exception.ResourceNotFoundException;
import com.example.it211_session12_bai1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookServiceImpl implements BookService {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    @Override
    public List<Book> getAllBooks() {
        return books;
    }

    @Override
    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Book not found for this id :: " + id));
    }

    @Override
    public Book createBook(Book book) {
        book.setId(counter.getAndIncrement());
        books.add(book);
        return book;
    }

    @Override
    public Book updateBook(Long id, Book bookDetails) {
        Book existingBook = getBookById(id);
        existingBook.setTitle(bookDetails.getTitle());
        existingBook.setAuthor(bookDetails.getAuthor());
        existingBook.setPrice(bookDetails.getPrice());
        return existingBook;
    }

    @Override
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        books.remove(book);
    }
}
