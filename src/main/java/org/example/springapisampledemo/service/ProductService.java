package org.example.springapisampledemo.service;

import org.example.springapisampledemo.dto.ProductRequest;
import org.example.springapisampledemo.dto.ProductResponse;
import org.example.springapisampledemo.dto.UpdateProductRequest;
import org.example.springapisampledemo.entity.Product;
import org.example.springapisampledemo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface ProductService {
    ProductResponse createProduct(ProductRequest request);
    List<ProductResponse> findAllProducts();
    ProductResponse updateProduct(Integer id, UpdateProductRequest productRequest);
    ProductResponse findProductById(Integer id);
    Boolean deleteProduct(Integer id);
}
