package org.lessons.java.spring_alexandria_library.controller.api;

import java.util.List;

import org.lessons.java.spring_alexandria_library.model.Category;
import org.lessons.java.spring_alexandria_library.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@CrossOrigin
@RequestMapping("/api/categories")
public class CategoryRestController {
    
    @Autowired
    private CategoryService service;

    @GetMapping
    public List<Category> index(){
        List<Category> categories = service.findAll();
        return categories;
    }
}
