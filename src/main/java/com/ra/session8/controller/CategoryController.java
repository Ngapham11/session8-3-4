package com.ra.session8.controller;

import com.ra.session8.model.Category;
import com.ra.session8.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @GetMapping("")
    public String CategoryHome(@RequestParam(defaultValue = "1") int page,
                               @RequestParam(defaultValue = "3") int size,
                               @RequestParam(defaultValue = "") String searchTitle,
                               Model model){
        List<Category>categoryList=categoryService.findAll(page, size, searchTitle);
        long totalElement=categoryService.countTotalElement(searchTitle);
        int totalPages=(int) Math.ceil((double) totalElement/(double) size);
        model.addAttribute("page",page);
        model.addAttribute("totalPages",totalPages);
        model.addAttribute("categoryList",categoryList);
        return "category_home";
    }
    @GetMapping("/add_category")
    public String addCategory(Model model){
        model.addAttribute("category",new Category());
        return "add_category";
    }
    @PostMapping("/save_category")
    public String saveCategory(Category category, Model model){
        if (categoryService.create(category)){
            return "redirect:/categories";
        }else {
            model.addAttribute("category",category);
            return "add_category";
        }
    }
    /*PathVariable là chỉ lấy giá trị id trên chính đường dẫn tài nguyên,
     còn @RequestParam là lấy giá trị sau dấu '?' thông qua key-value  */
    @GetMapping("/update/id/{id}")
    public String updateCategory(@PathVariable int id, Model model){
        Category category=categoryService.findById(id);
        model.addAttribute("category",category);
        return "update_category";
    }
    @PostMapping("/update_category")
    public String updateCategory(Category category,Model model){
        if (categoryService.update(category)){
            return "redirect:/categories";
        }else {
            model.addAttribute("category",category);
            return "add_category";
        }
    }
    @GetMapping("/delete/id/{id}")
    public String deleteCategory(@PathVariable int id){
        Category category=categoryService.findById(id);
        if (categoryService.delete(id)){
            return "redirect:/categories";
        }else {
            return "error";
        }
    }

}
