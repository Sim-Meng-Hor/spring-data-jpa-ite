package org.example.springapisampledemo.restControllers;

import org.example.springapisampledemo.dto.ProductRequest;
import org.example.springapisampledemo.dto.ProductResponse;
import org.example.springapisampledemo.dto.UpdateProductRequest;
import org.example.springapisampledemo.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductRestController {
    private final ProductService productService;

    public ProductRestController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> getProducts(){
        return productService.findAllProducts();
    }

   @PostMapping
    public ProductResponse createProduct(@RequestBody ProductRequest request){
        return productService.createProduct(request);
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Integer id){
        return productService.findProductById(id);
    }

    @PatchMapping
    public ProductResponse updateProduct(@PathVariable Integer id, @RequestBody UpdateProductRequest productRequest){
        return productService.updateProduct(id, productRequest);
    }

    @DeleteMapping("/{id}")
    public Boolean deleteProduct(@PathVariable Integer id){
        return productService.deleteProduct(id);
    }

}

