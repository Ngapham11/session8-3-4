package com.ra.session8.repository;

import com.ra.session8.model.Category;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;

import java.util.List;

public interface CategoryRepository {
    List<Category>findAll(int page,int size,String searchName);
    long countTotalElement(String searchName);
    boolean create(Category category);
    boolean update(Category category);
    boolean delete(long id);
    Category findById(long id);
}
