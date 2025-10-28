package com.authSystem.ServiceImp;

import java.io.IOException;
import java.util.List;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Dtos.CategoryDto;
import com.authSystem.Entity.Category;
import com.authSystem.Exceptions.CategoryNotFoundException;
import com.authSystem.Responses.HelperFun;
import com.authSystem.Responses.PagableResponse;
import com.authSystem.Service.CategoryService;
import com.authSystem.repos.CategoryRepo;

@Service
public class CategoryServiceImp implements CategoryService {
	@Autowired
	private CategoryRepo categoryRepo;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
    private ImageUploadService imageUploadService;

	@Override
	public CategoryDto createCategory(CategoryDto dto) {
		
		com.authSystem.Entity.Category cat=modelMapper.map(dto, com.authSystem.Entity.Category.class);
		
		com.authSystem.Entity.Category savedCat=categoryRepo.save(cat);
	
		
		return modelMapper.map(savedCat,CategoryDto.class);
	}

	@Override
	public CategoryDto updateCategory(CategoryDto dto, String id) {
		Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        if (dto.getName() != null) category.setName(dto.getName());
        if (dto.getDescription() != null) category.setDescription(dto.getDescription());

        Category updated = categoryRepo.save(category);
		
		return modelMapper.map(updated, CategoryDto.class);
	}

	@Override
	public void deleteCategory(String id) {
		Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
		categoryRepo.delete(category);
	}

	@Override
	public CategoryDto getSingleCategory(String id) {
		Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
		return modelMapper.map(category, CategoryDto.class);
	}

	@Override
	public PagableResponse<CategoryDto> getAllcategory(int pageNum, int pageSize, String sortBy, String sortOrder) {
		Sort sort=(sortOrder.equalsIgnoreCase("desc"))?(Sort.by(sortBy).descending()):(Sort.by(sortBy).ascending());
		Pageable pagable=PageRequest.of(pageNum, pageSize, sort);
		Page<Category> category=categoryRepo.findAll(pagable);
		PagableResponse<CategoryDto> dto=HelperFun.getPageResponse(category, CategoryDto.class, modelMapper);
		
		return dto;
	}

	@Override
	public PagableResponse<CategoryDto> searchCategory(String keyword,int pageNum, int pageSize, String sortBy, String sortOrder) {
		Sort sort=(sortOrder.equalsIgnoreCase("desc"))?(Sort.by(sortBy).descending()):(Sort.by(sortBy).ascending());
		Pageable pagable=PageRequest.of(pageNum, pageSize, sort);
		Page<Category> category=categoryRepo.findByNameContainingIgnoreCase(keyword, pagable);
		PagableResponse<CategoryDto> resp=HelperFun.getPageResponse(category, CategoryDto.class, modelMapper);
		return resp;
	}
	
	   @Override
	    public CategoryDto uploadCategoryImage(String categoryId, MultipartFile file) throws IOException {
	        Category category = categoryRepo.findById(categoryId)
	                .orElseThrow(() -> new RuntimeException("Category not found"));

	        if (category.getImageUrl() != null) {
	            throw new RuntimeException("Category already has an image. Use update instead.");
	        }

	        String imageUrl = imageUploadService.imageUploadService(file);
	        category.setImageUrl(imageUrl);
	        Category savedcategory= categoryRepo.save(category);
	        return modelMapper.map(savedcategory, CategoryDto.class);
	    }

	    @Override
	    public CategoryDto updateCategoryImage(String categoryId, MultipartFile file) throws Exception {
	        Category category = categoryRepo.findById(categoryId)
	                .orElseThrow(() -> new RuntimeException("Category not found"));

	        if (category.getImageUrl() != null && !category.getImageUrl().isEmpty()) {
	            String publicId = imageUploadService.extractPublicId(category.getImageUrl());
	            imageUploadService.deleteFile(publicId);
	        }

	        String newImageUrl = imageUploadService.imageUploadService(file);
	        category.setImageUrl(newImageUrl);
	        Category savedcategory= categoryRepo.save(category);
	        return modelMapper.map(savedcategory, CategoryDto.class);
	    }

	    @Override
	    public void deleteCategoryImage(String categoryId) {
	        Category category = categoryRepo.findById(categoryId)
	                .orElseThrow(() -> new RuntimeException("Category not found"));

	        if (category.getImageUrl() != null && !category.getImageUrl().isEmpty()) {
	            String publicId = imageUploadService.extractPublicId(category.getImageUrl());
	            try {
	                imageUploadService.deleteFile(publicId);
	            } catch (Exception e) {
	                System.err.println("Failed to delete category image: " + e.getMessage());
	            }
	        }

	        category.setImageUrl(null);
	        categoryRepo.save(category);
	    }

}
