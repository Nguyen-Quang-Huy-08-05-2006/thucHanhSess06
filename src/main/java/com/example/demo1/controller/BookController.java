package com.example.demo1.controller;

import com.example.demo1.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class BookController {
    private static List<Book> books = new ArrayList<>(
            Arrays.asList(
                    new Book(1,"Java Fundamental","Rikkei Education",150000.00),
                    new Book(2,"Java Advanced", "Rikkei Education",200000.00),
                    new Book(3,"Dac Nhan Tam", "Nguyen Van A",129000.00),
                    new Book(4,"Godfather", "Mario Puzzo",179000.00)
            )
    );
    @GetMapping("/books")
    public String getBooks(Model model){
        model.addAttribute("books",books);
        return "bookStore";
    }

    @GetMapping("/books/{id}")
    public String getBookDetail(@PathVariable int id, Model model){
        Book book = books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
        if(book != null){
            model.addAttribute("book", book);
            return "details";
        }
        return "redirect:/books";
    }
}
