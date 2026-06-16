package org.example.springapisampledemo.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springapisampledemo.dto.ProductRequest;
import org.example.springapisampledemo.dto.ProductResponse;
import org.example.springapisampledemo.dto.UpdateProductRequest;
import org.example.springapisampledemo.entity.Product;
import org.example.springapisampledemo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService{
//    inject the repository here

    private final ProductRepository productRepository;
    private Integer nextId = 11004;

    private ProductResponse mapToResponse(Product product){
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice()
        );
    }

    private Product mapToEntity(ProductRequest request){
        Product product = new Product();
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        return product;
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {
//        create entity product from the request
        var product = mapToEntity(request);
        product.setUserId(1);
        product.setId(nextId++);
        return mapToResponse(productRepository.createProduct(product));
    }

    @Override
    public List<ProductResponse> findAllProducts() {
        return productRepository.getAllProduct().stream()
                .map(this::mapToResponse)
                .toList();

    }

    @Override
    public ProductResponse updateProduct(Integer id, UpdateProductRequest request) {

//        find existing product
        var existingProduct = productRepository.findProductById(id);
        if (existingProduct == null){
            log.info("product with id {} not found", id);
            return null;
        }

        if(request.name()!=null)
            existingProduct.setName(request.name());
        if(request.description()!=null)
            existingProduct.setDescription(request.description());
        if(request.price()!=null)
            existingProduct.setPrice(request.price());
        // update product
        productRepository.updateProduct(existingProduct);
        return mapToResponse(existingProduct);
    }

    @Override
    public ProductResponse findProductById(Integer id) {
        var product = productRepository.findProductById(id);
        if (product == null){
            log.info("product with id {} not found", id);
            return null;
        }
        return mapToResponse(product);

    }

    @Override
    public Boolean deleteProduct(Integer id) {
        var product = productRepository.findProductById(id);
        if (product == null){
            log.info("product with id {} not found", id);
            return null;
        }
        productRepository.deleteProduct(id);
        return true;
    }
}
