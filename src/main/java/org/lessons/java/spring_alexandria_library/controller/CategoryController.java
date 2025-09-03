package org.lessons.java.spring_alexandria_library.controller;

import org.lessons.java.spring_alexandria_library.model.Book;
import org.lessons.java.spring_alexandria_library.model.Category;
import org.lessons.java.spring_alexandria_library.repository.CategoryRepository;
import org.lessons.java.spring_alexandria_library.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/categories")
public class CategoryController {
    
    @Autowired
    private CategoryService service;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping
    public String index(Model model){
        model.addAttribute("categories", service.findAll());
        return "categories/index";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable Integer id, Model model){
        model.addAttribute("category", service.getById(id));
        return "categories/show";
    }

    @GetMapping("/create")
    public String create(Model model){
        model.addAttribute("category", new Category());
        return "categories/create-or-edit";
    }

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("category") Category category, 
        BindingResult bindingResult,  Model model){
            if (bindingResult.hasErrors()){
                return "categories/create-or-edit";
            }

            service.create(category);
            return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model){
        model.addAttribute("category", service.getById(id));
        model.addAttribute("edit", true);
        return "categories/create-or-edit";
    }

    
    @PostMapping("/edit/{id}")
    public String edit(@Valid @ModelAttribute("category") Category category, BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()){
            return "categories/edit";
        }

        service.update(category);
        return "redirect:/categories";
    }

    @PostMapping("delete/{id}")
    public String delete(@PathVariable Integer id){
        // % cancellare una categoria ==> book.getCategories().remove(category)
        
        Category categoryToDelete = categoryRepository.findById(id).get();

        for (Book linkedBook : categoryToDelete.getBooks()) {
            linkedBook.getCategories().remove(categoryToDelete);
        }

        categoryRepository.delete(categoryToDelete);

        return "redirect:/categories";
    }

}
