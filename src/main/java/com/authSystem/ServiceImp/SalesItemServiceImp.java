package com.authSystem.ServiceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import com.authSystem.Dtos.CustomerDto;
import com.authSystem.Dtos.ProductDto;
import com.authSystem.Dtos.SaleItemDto;
import com.authSystem.Service.SaleItemService;



import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.authSystem.Dtos.SaleItemDto;
import com.authSystem.Entity.Product;
import com.authSystem.Entity.Sale;
import com.authSystem.Entity.SaleItem;
import com.authSystem.Entity.Stock;
import com.authSystem.Exceptions.ProductNotFoundException;
import com.authSystem.Exceptions.SaleItemNotFoundException;
import com.authSystem.Exceptions.SaleNotFoundException;
import com.authSystem.Service.SaleItemService;
import com.authSystem.repos.ProductRepo;
import com.authSystem.repos.SaleItemRepo;
import com.authSystem.repos.SaleRepo;
import com.authSystem.repos.StockRepo;

@Service
public class SalesItemServiceImp implements SaleItemService {

    @Autowired
    private SaleItemRepo saleItemRepo;

    @Autowired
    private SaleRepo saleRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private StockRepo stockRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public SaleItemDto addSaleItem(String saleId, SaleItemDto saleItemDto) {
        // Fetch Sale
        Sale sale = saleRepo.findById(saleId)
                .orElseThrow(() -> new SaleNotFoundException("Sale not found with ID: " + saleId));

        // Fetch Product
        Product product = productRepo.findById(saleItemDto.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + saleItemDto.getProductId()));

        // Fetch Stock
        Stock stock = stockRepo.findByProductProductId(product.getProductId())
                .orElseThrow(() -> new RuntimeException("Stock not found for product: " + product.getName()));

        // Check stock availability
        if (stock.getQuantity() < saleItemDto.getQuantity()) {
            throw new RuntimeException("Not enough stock available for product: " + product.getName());
        }

        // Deduct quantity from stock
        stock.setQuantity(stock.getQuantity() - saleItemDto.getQuantity());
        stock.setLastUpdated(LocalDateTime.now());
        stock.setLowStockAlert(stock.getQuantity() <= stock.getLowStockThreshold());
        stockRepo.save(stock);

        // Create new SaleItem
        SaleItem saleItem = new SaleItem();
        saleItem.setSale(sale);
        saleItem.setProduct(product);
        saleItem.setQuantity(saleItemDto.getQuantity());
        saleItem.setPrice(product.getPrice());
        saleItem.setTotal(product.getPrice() * saleItemDto.getQuantity());

        // Save SaleItem
        SaleItem savedItem = saleItemRepo.save(saleItem);

        // Update Sale total amount
        double updatedTotal = sale.getTotalAmount() + savedItem.getTotal();
        sale.setTotalAmount(updatedTotal);
        saleRepo.save(sale);

        // Prepare response DTO
        SaleItemDto responseDto = new SaleItemDto();
        responseDto.setSaleItemId(savedItem.getSaleItemId());
        responseDto.setProduct(modelMapper.map(product, ProductDto.class));
        responseDto.setQuantity(savedItem.getQuantity());
        responseDto.setPrice(savedItem.getPrice());
        responseDto.setTotal(savedItem.getTotal());

        return responseDto;
    }


    // 🔍 Get all items by Sale
    @Override
    public List<SaleItemDto> getItemsBySale(String saleId) {
        Sale sale = saleRepo.findById(saleId)
                .orElseThrow(() -> new SaleNotFoundException(saleId));

        return saleItemRepo.findBySale(sale).stream()
                .map(item -> modelMapper.map(item, SaleItemDto.class))
                .collect(Collectors.toList());
    }

    // 🗑️ Remove a SaleItem and restore stock
    @Override
    public void removeSaleItem(String saleItemId) {
        SaleItem saleItem = saleItemRepo.findById(saleItemId)
                .orElseThrow(() -> new SaleItemNotFoundException(saleItemId));

        // Restore stock
        Stock stock = stockRepo.findByProductProductId(saleItem.getProduct().getProductId())
                .orElseThrow(() -> new RuntimeException("Stock not found for product: " + saleItem.getProduct().getProductId()));

        stock.setQuantity(stock.getQuantity() + saleItem.getQuantity());
        stock.setLastUpdated(LocalDateTime.now());
        stockRepo.save(stock);

        saleItemRepo.delete(saleItem);
    }

    // 🔄 Update SaleItem quantity
    @Override
    public SaleItemDto updateSaleItem(String saleItemId, int newQuantity) {
        SaleItem saleItem = saleItemRepo.findById(saleItemId)
                .orElseThrow(() -> new SaleItemNotFoundException(saleItemId));

        Stock stock = stockRepo.findByProductProductId(saleItem.getProduct().getProductId())
                .orElseThrow(() -> new RuntimeException("Stock not found for product: " + saleItem.getProduct().getProductId()));

        int oldQuantity = saleItem.getQuantity();
        int diff = newQuantity - oldQuantity;

        if (diff > 0 && stock.getQuantity() < diff) {
            throw new RuntimeException("Not enough stock to increase quantity for product: " + saleItem.getProduct().getName());
        }

        // Update stock
        stock.setQuantity(stock.getQuantity() - diff);
        stock.setLastUpdated(LocalDateTime.now());
        stock.setLowStockAlert(stock.getQuantity() <= stock.getLowStockThreshold());
        stockRepo.save(stock);

        // Update SaleItem
        saleItem.setQuantity(newQuantity);
        saleItem.setTotal(newQuantity * saleItem.getPrice());
        SaleItem updatedItem = saleItemRepo.save(saleItem);

        return modelMapper.map(updatedItem, SaleItemDto.class);
    }

    // 🔍 Get all SaleItems
    @Override
    public List<SaleItemDto> getAllSaleItems() {
        return saleItemRepo.findAll().stream()
                .map(item -> modelMapper.map(item, SaleItemDto.class))
                .collect(Collectors.toList());
    }


	public static CustomerDto getCustomerById(String customerId) {
		// TODO Auto-generated method stub
		return null;
	}
}
