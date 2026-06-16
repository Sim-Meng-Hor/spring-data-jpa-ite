package org.example.springapisampledemo.repository;

import org.example.springapisampledemo.entity.Category;
import org.example.springapisampledemo.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
@Repository
public class CategoryRepository {

    private List<Category> categoryList = new ArrayList<>(){{
        add(new Category(1, "Fruit", "Hearth thing to eat ", true));
        add(new Category(2, "Drink", "Something that people can drink", true));
        add(new Category(3, "Vegetable", "Hearth thing to eat ", true));
        add(new Category(4, "Electronics", "Computers, Smartphones, Audio, Smart Home Devices", true));
    }};

    public List<Category> getAllCategory(){
        return categoryList;
    }
    public Category createCategory(Category category){
        categoryList.add(category);
        return category;
    }

    public Category updateCategory(Category updateCategory){
        for (int i = 0 ; i < categoryList.size(); i++ ){
            var product = categoryList.get(i);
            if (product.getId() == updateCategory.getId()){
                categoryList.set(i, product);
                return updateCategory;
            }
        }
        return null;
    }

    public Category findCategoryById(Integer id ){
        return categoryList.stream()
                .filter(category -> category.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Category with ID:"+id+" Not Found."));// NoSuchElementException


    }

    public boolean deleteCategory(Integer id){
        return categoryList.removeIf(category -> category.getId() == id);
    }

}
