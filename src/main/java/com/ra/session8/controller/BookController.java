package com.ra.session8.controller;

import com.ra.session8.model.Book;
import com.ra.session8.model.Category;
import com.ra.session8.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/book")
public class BookController {
    @Autowired
    BookService bookService;
    @GetMapping("")
    public String BookHome(@RequestParam (defaultValue = "1")int page,
                           @RequestParam (defaultValue = "3")int size,
                           @RequestParam(defaultValue = "")String searchTitle,
                           Model model){
        long totalElement=bookService.countElement(searchTitle);
        int totalPage=(int) Math.ceil((double) totalElement/(double) size);
        List<Book>books=bookService.getAllPagination(page,size,searchTitle);
        model.addAttribute("books",books);
        model.addAttribute("totalPage",totalPage);
        model.addAttribute("page",page);
        return "book_home";

    }
    @GetMapping("/delete/id/{id}")
    public String DeleteBook(@PathVariable long id){
        bookService.deleteBook(id);

        return "redirect:/book";
    }
    @GetMapping("/update/id/{id}")
    public String updateBook(@PathVariable long id,Model model){
        Book book=bookService.findById(id);
        System.out.println(book);
        model.addAttribute("book",book);
        return "update_book";
    }
    @PostMapping("/update")
    public String updateBook(@ModelAttribute Book book,Model model){
      if (bookService.updateBook(book)) {

         return "redirect:/book";
      }else {
          model.addAttribute("book",book);
          return "update_book";
      }
    }
}
