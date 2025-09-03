package org.lessons.java.spring_alexandria_library.service;

import java.util.List;
import java.util.Optional;

import org.lessons.java.spring_alexandria_library.model.Category;
import org.lessons.java.spring_alexandria_library.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> findAll(){
        return categoryRepository.findAll();
    }

    public List<Category> findAllSortedByName(){
        return categoryRepository.findAll(Sort.by("name"));
    }

    public Category create(Category category){
        return categoryRepository.save(category);
    }

    public Category update(Category category){
        return create(category);
    }

    public Category getById(Integer id){
        Optional<Category> categoryAttempt = categoryRepository.findById(id);
        return categoryAttempt.get();
    }

    public void deleteById(Integer id){
        categoryRepository.deleteById(id);
    }

    public void delete(Category category){
        deleteById(category.getId());
    }

    public boolean exists(Category category){
        return categoryRepository.existsById(category.getId());
    }

    public Optional<Category> findById(Integer id){
        return categoryRepository.findById(id);
    }
}
