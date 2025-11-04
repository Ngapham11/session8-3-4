package com.ra.session8.service;

import com.ra.session8.model.Category;
import com.ra.session8.repository.CategoryRepository;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoryServiceImp implements CategoryService{
    @Autowired
    private CategoryRepository categoryRepository;
    @Override
    public List<Category> findAll(int page, int size, String searchName) {
        return categoryRepository.findAll(page,size,searchName);
    }

    @Override
    public long countTotalElement(String searchName) {
        return categoryRepository.countTotalElement(searchName);
    }

    @Override
    public boolean create(Category category) {
        return categoryRepository.create(category);
    }

    @Override
    public boolean update(Category category) {
        return categoryRepository.update(category);
    }

    @Override
    public boolean delete(long id) {

        return categoryRepository.delete(id);
    }

    @Override
    public Category findById(long id) {
        return categoryRepository.findById(id);
    }
}
