package com.ra.session8.service;

import com.ra.session8.model.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllPagination(int page, int size, String searchTitle);
    long countElement(String searchTitle);
    boolean deleteBook(long id);
    boolean updateBook(Book book);
    Book findById(long id);
}
