package com.authSystem.Service;


import java.util.List;

import com.authSystem.Dtos.SaleItemDto;

public interface SaleItemService {

    // ➕ Add item to a sale
    SaleItemDto addSaleItem(String saleId, SaleItemDto saleItemDto);

    // 🔍 Get all items for a sale
    List<SaleItemDto> getItemsBySale(String saleId);

    // 🗑️ Remove a sale item
    void removeSaleItem(String saleItemId);

    // 🔄 Update quantity of a sale item
    SaleItemDto updateSaleItem(String saleItemId, int newQuantity);

    // 🔍 Get all sale items
    List<SaleItemDto> getAllSaleItems();
}
