package com.authSystem.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Dtos.PriceHistoryListDto;
import com.authSystem.Dtos.ProductDto;
import com.authSystem.Responses.PagableResponse;

public interface ProductService {
	
	public ProductDto createProduct(ProductDto dto);
	public ProductDto updateProduct(ProductDto dto,String id);
	public void deletProduct(String id);
	public ProductDto getSingleProduct(String id);
	public PagableResponse<ProductDto> getAllProduct(int pageNum, int pageSize, String sortBy, String sortOrder);
	public PagableResponse<ProductDto> searchProduct(String keyword,int pageNum, int pageSize, String sortBy, String sortOrder);
	public PagableResponse< ProductDto> getProductByCategoryId(String categoryId,int pageNum, int pageSize, String sortBy, String sortOrder);
	public PriceHistoryListDto addpriceHistory(String productId, PriceHistoryListDto dto);
	public  List<PriceHistoryListDto> getPriceHistory(String productId);
	
	ProductDto uploadProductImage(String productId, MultipartFile file) throws IOException;

    ProductDto updateProductImage(String productId, MultipartFile file) throws IOException, Exception;

    void deleteProductImage(String productId);

}
