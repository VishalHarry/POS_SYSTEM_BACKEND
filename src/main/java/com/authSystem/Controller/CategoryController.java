package com.authSystem.Controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Dtos.CategoryDto;
import com.authSystem.Responses.MessageResponse;
import com.authSystem.Responses.PagableResponse;
import com.authSystem.Service.CategoryService;

@RestController

public class CategoryController {
	
	@Autowired
	private CategoryService categoryService;
	
	     @PostMapping("/api/categories")
	    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
	    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto dto) {
	        return new ResponseEntity<>(categoryService.createCategory(dto), HttpStatus.CREATED);
	    }
	     
	     @PutMapping("/api/categories/{id}")
	     @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
	     public ResponseEntity<CategoryDto> updateCategory(@RequestBody CategoryDto dto, @PathVariable String id) {
	         return new ResponseEntity<>(categoryService.updateCategory(dto, id), HttpStatus.OK);
	     }

	     
	     @DeleteMapping("/api/categories/{id}")
	     @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
	     public ResponseEntity<MessageResponse> deleteCategory(@PathVariable String id) {
	         categoryService.deleteCategory(id);
	         MessageResponse resp=new MessageResponse();
	         resp.setMessage("Category Delete Successfully !!");
	         resp.setStatus(HttpStatus.OK);
	         resp.setSuccess(true);
	         
	         return new ResponseEntity<MessageResponse>(resp,HttpStatus.OK);
	     }

	     
	     @GetMapping("/user/getCategory/{id}")
	     @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
	     public ResponseEntity<CategoryDto> getCategory(@PathVariable String id) {
	         return new ResponseEntity<>(categoryService.getSingleCategory(id), HttpStatus.OK);
	     }

	    
	     @GetMapping("/user/getAllCategorys")
	     @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
	     public ResponseEntity<PagableResponse<CategoryDto>> getAllCategories(
	             @RequestParam(value = "pageNum", defaultValue = "0") int pageNum,
	             @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
	             @RequestParam(value = "sortBy", defaultValue = "name") String sortBy,
	             @RequestParam(value = "sortOrder", defaultValue = "asc") String sortOrder) {

	         return new ResponseEntity<>(
	                 categoryService.getAllcategory(pageNum, pageSize, sortBy, sortOrder), HttpStatus.OK);
	     }

	     
	     @GetMapping("/user/category/search")
	     @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
	     public ResponseEntity<PagableResponse<CategoryDto>> searchCategory(
	             @RequestParam String keyword,
	             @RequestParam(value = "pageNum", defaultValue = "0") int pageNum,
	             @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
	             @RequestParam(value = "sortBy", defaultValue = "name") String sortBy,
	             @RequestParam(value = "sortOrder", defaultValue = "asc") String sortOrder) {

	         return new ResponseEntity<>(
	                 categoryService.searchCategory(keyword, pageNum, pageSize, sortBy, sortOrder),
	                 HttpStatus.OK);
	     }
	     
	     @PostMapping("/user/{categoryId}/upload-image")
	     public CategoryDto uploadImage(@PathVariable String categoryId, @RequestParam("file") MultipartFile file) throws IOException {
	         return categoryService.uploadCategoryImage(categoryId, file);
	     }

	     @PutMapping("/user/{categoryId}/update-image")
	     public CategoryDto updateImage(@PathVariable String categoryId, @RequestParam("file") MultipartFile file) throws Exception {
	         return categoryService.updateCategoryImage(categoryId, file);
	     }

	     @DeleteMapping("/user/{categoryId}/delete-image")
	     public ResponseEntity<MessageResponse> deleteImage(@PathVariable String categoryId) {
	    	 categoryService.deleteCategoryImage(categoryId);
	    	 MessageResponse resp=new MessageResponse();
	    	 resp.setMessage("Category image deleted successfully from Cloudinary and DB");
	    	 resp.setStatus(HttpStatus.OK);
	    	 resp.setSuccess(true);
	        return new ResponseEntity<MessageResponse>(resp,HttpStatus.OK);
	     }

}
