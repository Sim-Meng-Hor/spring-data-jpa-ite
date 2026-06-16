package org.example.springapisampledemo.repository;

import org.example.springapisampledemo.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class ProductRepository {

    private List<Product> productList = new ArrayList<>(){{
        add(new Product(1, "Jinro Soju", "Korea drink", 2,2));
        add(new Product(2, "Coca cola", "Nice when cool", 1,3));
        add(new Product(3, "Pepsi", "drink", 1,9));
        add(new Product(4, "Fanta", "Fantastic drink", 1,5));
    }};

    public List<Product> getAllProduct(){
        return productList;
    }

    public Product createProduct(Product product) {
        productList.add(product);
        return product;
    }

    public Product updateProduct(Product updateProduct){
        for (int i = 0 ; i < productList.size(); i++ ){
            var product = productList.get(i);
            if (product.getId() == updateProduct.getId()){
                productList.set(i, product);
                return updateProduct;
            }
        }
        return null;
    }

    public Product findProductById(Integer id ){
        return productList.stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Product with ID:"+id+" Not Found."));// NoSuchElementException


    }

    public boolean deleteProduct(Integer id){
        return productList.removeIf(product -> product.getId() == id);
    }
}
