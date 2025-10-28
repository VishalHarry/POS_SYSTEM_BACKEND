package com.authSystem.ServiceImp;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Dtos.PriceHistoryListDto;
import com.authSystem.Dtos.ProductDto;
import com.authSystem.Entity.Category;
import com.authSystem.Entity.PriceHistoryList;
import com.authSystem.Entity.Product;
import com.authSystem.Exceptions.CategoryNotFoundException;
import com.authSystem.Exceptions.ProductNotFoundException;
import com.authSystem.Responses.HelperFun;
import com.authSystem.Responses.PagableResponse;
import com.authSystem.Service.ProductService;
import com.authSystem.repos.CategoryRepo;
import com.authSystem.repos.PriceHistoryRepo;
import com.authSystem.repos.ProductRepo;

@Service
public class ProductServiceImp implements ProductService {
	@Autowired
	private ProductRepo productRepo;
	@Autowired
	private CategoryRepo categoryRepo;
	@Autowired
	private PriceHistoryRepo priceHistoryRepo;
	@Autowired
	private ModelMapper modelMapper;
	 @Autowired
	    private ImageUploadService imageUploadService; // Cloudinary service

	@Override
	public ProductDto createProduct(ProductDto dto) {
		 Product product = modelMapper.map(dto, Product.class);

	        if (dto.getCategoryId() != null) {
	            com.authSystem.Entity.Category category = categoryRepo.findById(dto.getCategoryId())
	                    .orElseThrow(() -> new CategoryNotFoundException(dto.getCategoryId()));
	            product.setCategory(category);
	        }

	        Product saved = productRepo.save(product);
	        return modelMapper.map(saved, ProductDto.class);
		
	}

	@Override
	public ProductDto updateProduct(ProductDto dto, String id) {
		
		Product product = productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        if (dto.getName() != null) product.setName(dto.getName());
        if (dto.getDescription() != null) product.setDescription(dto.getDescription());
        if (dto.getPrice() != 0) product.setPrice(dto.getPrice());
        if (dto.getQuantity() != 0) product.setQuantity(dto.getQuantity());

        if (dto.getCategoryId() != null) {
            Category category = categoryRepo.findById(dto.getCategoryId())
                    .orElseThrow(() -> new CategoryNotFoundException(dto.getCategoryId()));
            product.setCategory(category);
        }

        Product updated = productRepo.save(product);
        return modelMapper.map(updated, ProductDto.class);
	}

	@Override
	public void deletProduct(String id) {
	    Product product = productRepo.findById(id)
	            .orElseThrow(() -> new ProductNotFoundException(id));

	    // 1️⃣ Delete image from Cloudinary if exists
	    if (product.getImageUrl() != null && !product.getImageUrl().isEmpty()) {
	        String publicId = imageUploadService.extractPublicId(product.getImageUrl());
	        try {
	            imageUploadService.deleteFile(publicId);
	        } catch (Exception e) {
	            System.err.println("Failed to delete product image from Cloudinary: " + e.getMessage());
	        }
	    }

	    // 2️⃣ Delete product from DB
	    productRepo.delete(product);
	}


	@Override
	public ProductDto getSingleProduct(String id) {
		Product product = productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return modelMapper.map(product, ProductDto.class);
	}

	@Override
	public PagableResponse<ProductDto> getAllProduct(int pageNum, int pageSize, String sortBy, String sortOrder) {
		 Sort sort = sortOrder.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
	        Pageable pageable = PageRequest.of(pageNum, pageSize, sort);

	        Page<Product> page = productRepo.findAll(pageable);
	        return HelperFun.getPageResponse(page, ProductDto.class, modelMapper);
	}

	@Override
	public PagableResponse<ProductDto> searchProduct(String keyword, int pageNum, int pageSize, String sortBy,
			String sortOrder) {
		 Sort sort = sortOrder.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
	        Pageable pageable = PageRequest.of(pageNum, pageSize, sort);

	        Page<Product> page = productRepo.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword, pageable);
	        return HelperFun.getPageResponse(page, ProductDto.class, modelMapper);
	}

	@Override
	public PagableResponse<ProductDto> getProductByCategoryId(String categoryId, int pageNum, int pageSize,
	        String sortBy, String sortOrder) {

	    // Ensure category exists
	    categoryRepo.findById(categoryId)
	        .orElseThrow(() -> new CategoryNotFoundException(categoryId));

	    Sort sort = sortOrder.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
	    Pageable pageable = PageRequest.of(pageNum, pageSize, sort);

	    Page<Product> page = productRepo.findByCategoryCategoryId(categoryId, pageable);

	    return HelperFun.getPageResponse(page, ProductDto.class, modelMapper);
	}


	@Override
	public PriceHistoryListDto addpriceHistory(String productId, PriceHistoryListDto dto) {
	    // Fetch product
	    Product product = productRepo.findById(productId)
	            .orElseThrow(() -> new ProductNotFoundException(productId));

	    // Create price history
	    PriceHistoryList history = new PriceHistoryList();
	    history.setProduct(product);
	    history.setOldPrice(product.getPrice()); // Old price = current product price
	    history.setNewPrice(dto.getNewPrice());
	    history.setChangeDate(LocalDateTime.now());

	    // Save price history
	    PriceHistoryList saved = priceHistoryRepo.save(history);

	    // Update product price
	    product.setPrice(dto.getNewPrice());
	    productRepo.save(product); // Save updated product

	    return modelMapper.map(saved, PriceHistoryListDto.class);
	}


	@Override
	public List<PriceHistoryListDto> getPriceHistory(String productId) {
		Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        List<PriceHistoryList> historyList = priceHistoryRepo.findByProduct(product);
        return historyList.stream()
                .map(h -> modelMapper.map(h, PriceHistoryListDto.class))
                .collect(Collectors.toList());
	}
	
	  @Override
	    public ProductDto uploadProductImage(String productId, MultipartFile file) throws IOException {
	        Product product = productRepo.findById(productId)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        if (product.getImageUrl() != null) {
	            throw new RuntimeException("Product already has an image. Use update instead.");
	        }

	        String imageUrl = imageUploadService.imageUploadService(file);
	        product.setImageUrl(imageUrl);
	        Product savedPeoduct= productRepo.save(product);
	        return modelMapper.map(savedPeoduct, ProductDto.class);
	    }

	    @Override
	    public ProductDto updateProductImage(String productId, MultipartFile file) throws Exception {
	        Product product = productRepo.findById(productId)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        if (product.getImageUrl() != null && !product.getImageUrl().isEmpty()) {
	            String publicId = imageUploadService.extractPublicId(product.getImageUrl());
	            imageUploadService.deleteFile(publicId);
	        }

	        String newImageUrl = imageUploadService.imageUploadService(file);
	        product.setImageUrl(newImageUrl);
	        Product savedPeoduct= productRepo.save(product);
	        return modelMapper.map(savedPeoduct, ProductDto.class);
	    }

	    @Override
	    public void deleteProductImage(String productId) {
	        Product product = productRepo.findById(productId)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        if (product.getImageUrl() != null && !product.getImageUrl().isEmpty()) {
	            String publicId = imageUploadService.extractPublicId(product.getImageUrl());
	            try {
	                imageUploadService.deleteFile(publicId);
	            } catch (Exception e) {
	                System.err.println("Failed to delete product image: " + e.getMessage());
	            }
	        }

	        product.setImageUrl(null);
	        productRepo.save(product);
	    }

}
