package com.authSystem.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Dtos.CategoryDto;
import com.authSystem.Responses.PagableResponse;

public interface CategoryService {
	
	CategoryDto createCategory(CategoryDto dto);
	
	CategoryDto updateCategory(CategoryDto dto,String id);
	 
	void deleteCategory(String id);
	
	CategoryDto getSingleCategory(String id);
	
	PagableResponse<CategoryDto> getAllcategory(int pageNum, int pageSize, String sortBy, String sortOrder);
	
	PagableResponse<CategoryDto> searchCategory(String keyword,int pageNum, int pageSize, String sortBy, String sortOrder);
	
	 CategoryDto uploadCategoryImage(String categoryId, MultipartFile file) throws IOException;

	    CategoryDto updateCategoryImage(String categoryId, MultipartFile file) throws IOException, Exception;

	    void deleteCategoryImage(String categoryId);

}
