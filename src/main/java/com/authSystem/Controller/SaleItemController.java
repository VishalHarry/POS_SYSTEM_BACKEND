package com.authSystem.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.authSystem.Dtos.SaleItemDto;
import com.authSystem.Service.SaleItemService;

@RestController
@RequestMapping("/api/sales/items")
public class SaleItemController {

    @Autowired
    private SaleItemService saleItemService;

    // ➕ Add an item to a sale
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @PostMapping("/{saleId}")
    public ResponseEntity<SaleItemDto> addSaleItem(
            @PathVariable String saleId,
            @RequestBody SaleItemDto saleItemDto) {
        SaleItemDto addedItem = saleItemService.addSaleItem(saleId, saleItemDto);
        return ResponseEntity.ok(addedItem);
    }

    // 🔍 Get all items for a sale
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @GetMapping("/sale/{saleId}")
    public ResponseEntity<List<SaleItemDto>> getItemsBySale(@PathVariable String saleId) {
        List<SaleItemDto> items = saleItemService.getItemsBySale(saleId);
        return ResponseEntity.ok(items);
    }

    // 🗑️ Remove a sale item
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @DeleteMapping("/{saleItemId}")
    public ResponseEntity<Void> removeSaleItem(@PathVariable String saleItemId) {
        saleItemService.removeSaleItem(saleItemId);
        return ResponseEntity.noContent().build();
    }

    // 🔄 Update quantity of a sale item
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @PutMapping("/{saleItemId}")
    public ResponseEntity<SaleItemDto> updateSaleItem(
            @PathVariable String saleItemId,
            @RequestParam int newQuantity) {
        SaleItemDto updatedItem = saleItemService.updateSaleItem(saleItemId, newQuantity);
        return ResponseEntity.ok(updatedItem);
    }

    // 🔍 Get all sale items
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping
    public ResponseEntity<List<SaleItemDto>> getAllSaleItems() {
        List<SaleItemDto> items = saleItemService.getAllSaleItems();
        return ResponseEntity.ok(items);
    }
}
