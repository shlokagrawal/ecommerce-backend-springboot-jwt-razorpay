package com.shlok.ecommercebackendproject.controller;

import com.shlok.ecommercebackendproject.exception.ProductException;
import com.shlok.ecommercebackendproject.model.Product;
import com.shlok.ecommercebackendproject.request.CreateProductRequest;
import com.shlok.ecommercebackendproject.response.ApiResponse;
import com.shlok.ecommercebackendproject.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
public class AdminProductController {

    private ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/")
    public ResponseEntity<Product> createProductHandler(@RequestBody CreateProductRequest createProductRequest) throws ProductException {
        Product createdProduct = productService.createProduct(createProductRequest);
        return new ResponseEntity<Product>(createdProduct, HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{productId}/delete")
    public ResponseEntity<ApiResponse> deleteProductHandler(@PathVariable Long productId) throws ProductException{
        System.out.println("Delete product controller ....");
        String message = productService.deleteProduct(productId);
        System.out.println("Delete product controller .... message "+message);
        ApiResponse response = new ApiResponse(message,true);
        return new ResponseEntity<ApiResponse>(response,HttpStatus.ACCEPTED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Product>> findAllProduct(){
        List<Product> products = productService.getAllProducts();
        return new ResponseEntity<List<Product>>(products,HttpStatus.OK);
    }

    @PutMapping("/{productId}/update")
    public ResponseEntity<Product> updateProductHandler(@RequestBody Product product,@PathVariable Long productId) throws ProductException{
        Product updatedProduct = productService.updateProduct(productId, product);
        return new ResponseEntity<Product>(updatedProduct,HttpStatus.OK);
    }

    @PostMapping("/creates")
    public ResponseEntity<ApiResponse> createMultipleProduct(@RequestBody CreateProductRequest[] createProductRequests) throws ProductException{

        for(CreateProductRequest product:createProductRequests) {
            productService.createProduct(product);
        }

        ApiResponse response = new ApiResponse("Products created successfully. ",true);
        return new ResponseEntity<ApiResponse>(response,HttpStatus.ACCEPTED);
    }

}
