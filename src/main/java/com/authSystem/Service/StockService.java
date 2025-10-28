package com.authSystem.Service;

import java.util.List;

import com.authSystem.Dtos.StockDto;

public interface StockService {
	// ➕ Add new stock for a product
    StockDto addStock(String productId, StockDto stockDto);

    // 🔄 Update stock quantity manually (admin/manager)
    StockDto updateStock(String stockId, StockDto stockDto);

    // 🔍 Get stock details by ID
    StockDto getStockById(String stockId);

    // 📦 Get all stocks
    List<StockDto> getAllStocks();

    // 🗑️ Delete stock
    void deleteStock(String stockId);

    // 🚨 Low stock alert
    List<StockDto> getLowStockProducts(int threshold);

    // 🧮 Auto update after sales
    void decreaseStockAfterSale(String productId, int quantitySold);

    // 🔄 Refill stock
    StockDto restockProduct(String productId, int quantityToAdd);
}
