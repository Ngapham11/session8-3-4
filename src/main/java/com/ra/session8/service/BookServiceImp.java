package com.ra.session8.service;

import com.ra.session8.model.Book;
import com.ra.session8.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BookServiceImp implements BookService{
    @Autowired
    private BookRepository bookRepository;
    @Override
    public List<Book> getAllPagination(int page, int size, String searchTitle) {
        return bookRepository.getAllPagination(page, size, searchTitle);
    }

    @Override
    public long countElement(String searchTitle) {
        return bookRepository.countElement(searchTitle);
    }

    @Override
    public boolean deleteBook(long id) {
        return bookRepository.deleteBook(id);
    }

    @Override
    public boolean updateBook(Book book) {
        return bookRepository.updateBook(book);
    }

    @Override
    public Book findById(long id) {
        return bookRepository.findById(id);

    }
}
