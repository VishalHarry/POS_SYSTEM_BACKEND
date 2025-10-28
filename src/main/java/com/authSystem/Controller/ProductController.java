package com.authSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Service.ProductService;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.authSystem.Dtos.PriceHistoryListDto;
import com.authSystem.Dtos.ProductDto;
import com.authSystem.Responses.MessageResponse;
import com.authSystem.Responses.PagableResponse;
import com.authSystem.Service.ProductService;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    // Create product - Admin & Manager
    @PostMapping("/api/products")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto dto) {
        return new ResponseEntity<>(productService.createProduct(dto), HttpStatus.CREATED);
    }

    // Update product - Admin & Manager
    @PutMapping("/api/products/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<ProductDto> updateProduct(@RequestBody ProductDto dto, @PathVariable String id) {
        return new ResponseEntity<>(productService.updateProduct(dto, id), HttpStatus.OK);
    }

    // Delete product - Admin & Manager
    @DeleteMapping("/api/products/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<MessageResponse> deleteProduct(@PathVariable String id) {
        productService.deletProduct(id);
        MessageResponse resp=new MessageResponse();
        resp.setMessage("Product Delete Successfully !!");
        resp.setStatus(HttpStatus.OK);
        resp.setSuccess(true);
        
        return new ResponseEntity<>(resp,HttpStatus.OK);
    }

    // Get single product - All roles
    @GetMapping("/user/getsingleProduct/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
    public ResponseEntity<ProductDto> getProduct(@PathVariable String id) {
        return new ResponseEntity<>(productService.getSingleProduct(id), HttpStatus.OK);
    }

    // Get all products with pagination & sorting - All roles
    @GetMapping("/user/getAllProduct")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
    public ResponseEntity<PagableResponse<ProductDto>> getAllProducts(
            @RequestParam(value = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "name") String sortBy,
            @RequestParam(value = "sortOrder", defaultValue = "asc") String sortOrder) {

        return new ResponseEntity<>(
                productService.getAllProduct(pageNum, pageSize, sortBy, sortOrder), HttpStatus.OK);
    }

    // Search products - All roles
    @GetMapping("/user/product/search")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
    public ResponseEntity<PagableResponse<ProductDto>> searchProducts(
            @RequestParam String keyword,
            @RequestParam(value = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "name") String sortBy,
            @RequestParam(value = "sortOrder", defaultValue = "asc") String sortOrder) {

        return new ResponseEntity<>(
                productService.searchProduct(keyword, pageNum, pageSize, sortBy, sortOrder), HttpStatus.OK);
    }

    // Get products by category - All roles
    @GetMapping("/user/category/{categoryId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
    public ResponseEntity<PagableResponse<ProductDto>> getProductsByCategory(
            @PathVariable String categoryId,
            @RequestParam(value = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "name") String sortBy,
            @RequestParam(value = "sortOrder", defaultValue = "asc") String sortOrder) {

        return new ResponseEntity<>(
                productService.getProductByCategoryId(categoryId, pageNum, pageSize, sortBy, sortOrder),
                HttpStatus.OK);
    }

    // Add price history - Admin & Manager
    @PostMapping("/api/products/{productId}/price-history")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<PriceHistoryListDto> addPriceHistory(
            @PathVariable String productId,
            @RequestBody PriceHistoryListDto dto) {

        return new ResponseEntity<>(productService.addpriceHistory(productId, dto), HttpStatus.CREATED);
    }

    // Get price history of a product - All roles
    @GetMapping("/user/{productId}/price-history")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
    public ResponseEntity<List<PriceHistoryListDto>> getPriceHistory(@PathVariable String productId) {
        return new ResponseEntity<>(productService.getPriceHistory(productId), HttpStatus.OK);
    }
    

    @PostMapping("/api/products/{productId}/upload-image")
    public ProductDto uploadImage(@PathVariable String productId, @RequestParam("file") MultipartFile file) throws IOException {
        return productService.uploadProductImage(productId, file);
    }

    @PutMapping("/api/products/{productId}/update-image")
    public ProductDto updateImage(@PathVariable String productId, @RequestParam("file") MultipartFile file) throws Exception {
        return productService.updateProductImage(productId, file);
    }

    @DeleteMapping("/api/products/{productId}/delete-image")
    public ResponseEntity<MessageResponse> deleteImage(@PathVariable String productId) {
    	productService.deleteProductImage(productId);
    	 MessageResponse resp=new MessageResponse();
         resp.setMessage("Product image deleted successfully from Cloudinary and DB");
         resp.setStatus(HttpStatus.OK);
         resp.setSuccess(true);
         
         return new ResponseEntity<>(resp,HttpStatus.OK);
    	
    }

}

