package com.ra.session8.service;

import com.ra.session8.model.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll(int page, int size, String searchName);
    long countTotalElement(String searchName);
    boolean create(Category category);
    boolean update(Category category);
    boolean delete(long id);
    Category findById(long id);
}
