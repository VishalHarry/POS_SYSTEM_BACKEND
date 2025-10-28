package com.authSystem.ServiceImp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.authSystem.Dtos.StockDto;
import com.authSystem.Entity.Product;
import com.authSystem.Entity.Stock;
import com.authSystem.Exceptions.ProductNotFoundException;
import com.authSystem.Exceptions.StockNotFoundException;
import com.authSystem.Service.StockService;
import com.authSystem.repos.ProductRepo;
import com.authSystem.repos.StockRepo;

@Service
public class StockServiceImp implements StockService {
    
    @Autowired
    private StockRepo stockRepo;
    
    @Autowired
    private ProductRepo productRepo;
    
    @Autowired
    private ModelMapper modelMapper;

    // ➕ Add Stock Entry
    @Override
    public StockDto addStock(String productId, StockDto dto) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        Stock stock = new Stock();
        stock.setProduct(product);
        stock.setQuantity(dto.getQuantity());

        // Set threshold
        stock.setLowStockThreshold(dto.getLowStockThreshold() > 0 ? dto.getLowStockThreshold() : 10);

        // Low stock alert
        stock.setLowStockAlert(stock.getQuantity() <= stock.getLowStockThreshold());
        stock.setUpdatedBy(dto.getUpdatedBy());
        stock.setLastUpdated(LocalDateTime.now());

        Stock saved = stockRepo.save(stock);

        // Update product total quantity
        product.setQuantity(dto.getQuantity());
        productRepo.save(product);

        return modelMapper.map(saved, StockDto.class);
    }

    // 🔄 Update Stock
    @Override
    public StockDto updateStock(String stockId, StockDto dto) {
        Stock stock = stockRepo.findById(stockId)
                .orElseThrow(() -> new StockNotFoundException(stockId));

        Product product = stock.getProduct();

        int oldQuantity = stock.getQuantity();
        int newQuantity = dto.getQuantity();
       

        stock.setQuantity(newQuantity);
        stock.setLowStockThreshold(dto.getLowStockThreshold() > 0 ? dto.getLowStockThreshold() : stock.getLowStockThreshold());
        stock.setLowStockAlert(stock.getQuantity() <= stock.getLowStockThreshold());
        stock.setUpdatedBy(dto.getUpdatedBy());
        stock.setLastUpdated(LocalDateTime.now());

        Stock updatedStock = stockRepo.save(stock);

        // Sync product total quantity
        product.setQuantity(newQuantity);
        productRepo.save(product);

        return modelMapper.map(updatedStock, StockDto.class);
    }

    // 🔍 Get Stock by ID
    @Override
    public StockDto getStockById(String stockId) {
        Stock stock = stockRepo.findById(stockId)
                .orElseThrow(() -> new StockNotFoundException(stockId));
        return modelMapper.map(stock, StockDto.class);
    }

    // 📦 Get All Stocks
    @Override
    public List<StockDto> getAllStocks() {
        return stockRepo.findAll()
                .stream()
                .map(stock -> modelMapper.map(stock, StockDto.class))
                .collect(Collectors.toList());
    }

    // 🗑️ Delete Stock
    @Override
    public void deleteStock(String stockId) {
        Stock stock = stockRepo.findById(stockId)
                .orElseThrow(() -> new StockNotFoundException(stockId));

        Product product = stock.getProduct();
        product.setQuantity(product.getQuantity() - stock.getQuantity());
        productRepo.save(product);

        stockRepo.delete(stock);
    }

    // 🚨 Low Stock Products
    @Override
    public List<StockDto> getLowStockProducts(int threshold) {
        return stockRepo.findAll()
                .stream()
                .filter(stock -> stock.getQuantity() <= threshold)
                .peek(stock -> {
                    stock.setLowStockAlert(true);
                    stockRepo.save(stock);
                })
                .map(stock -> modelMapper.map(stock, StockDto.class))
                .collect(Collectors.toList());
    }

    // 🧮 Decrease Stock After Sale
    @Override
    public void decreaseStockAfterSale(String productId, int soldQuantity) {
        Stock stock = stockRepo.findByProductProductId(productId)
                .orElseThrow(() -> new StockNotFoundException("No stock found for product ID: " + productId));

        if (stock.getQuantity() < soldQuantity) {
            throw new RuntimeException("Not enough stock available for product ID: " + productId);
        }

        stock.setQuantity(stock.getQuantity() - soldQuantity);
        stock.setLastUpdated(LocalDateTime.now());
        stock.setLowStockAlert(stock.getQuantity() <= stock.getLowStockThreshold());
        stockRepo.save(stock);

        // Sync product quantity
        Product product = stock.getProduct();
        product.setQuantity(product.getQuantity() - soldQuantity);
        productRepo.save(product);
    }

    // 🔄 Refill Stock
    @Override
    public StockDto restockProduct(String productId, int addedQuantity) {
        Stock stock = stockRepo.findByProductProductId(productId)
                .orElseThrow(() -> new StockNotFoundException("No stock found for product ID: " + productId));

        stock.setQuantity(stock.getQuantity() + addedQuantity);
        stock.setLastUpdated(LocalDateTime.now());
        stock.setLowStockAlert(stock.getQuantity() <= stock.getLowStockThreshold());

        Stock updated = stockRepo.save(stock);

        // Sync product quantity
        Product product = stock.getProduct();
        product.setQuantity(product.getQuantity() + addedQuantity);
        productRepo.save(product);

        return modelMapper.map(updated, StockDto.class);
    }
}
