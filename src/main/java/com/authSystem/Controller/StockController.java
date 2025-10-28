package com.authSystem.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.authSystem.Dtos.StockDto;
import com.authSystem.Responses.MessageResponse;
import com.authSystem.Service.StockService;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    @Autowired
    private StockService stockService;

    // ➕ Add new stock for a product
    @PostMapping("/{productId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<StockDto> addStock(@PathVariable String productId, @RequestBody StockDto stockDto) {
        return new ResponseEntity<>(stockService.addStock(productId, stockDto), HttpStatus.CREATED);
    }

    // 🔄 Update stock manually
    @PutMapping("/{stockId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<StockDto> updateStock(@PathVariable String stockId, @RequestBody StockDto stockDto) {
        return new ResponseEntity<>(stockService.updateStock(stockId, stockDto), HttpStatus.OK);
    }

    // 🔍 Get stock by ID
    @GetMapping("/{stockId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
    public ResponseEntity<StockDto> getStockById(@PathVariable String stockId) {
        return new ResponseEntity<>(stockService.getStockById(stockId), HttpStatus.OK);
    }

    // 📦 Get all stocks
    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER','ROLE_USER')")
    public ResponseEntity<List<StockDto>> getAllStocks() {
        return new ResponseEntity<>(stockService.getAllStocks(), HttpStatus.OK);
    }

    // 🗑️ Delete stock
    @DeleteMapping("/{stockId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<MessageResponse> deleteStock(@PathVariable String stockId) {
        stockService.deleteStock(stockId);
        MessageResponse resp=new MessageResponse();
        resp.setMessage("Product Delete Successfully !!");
        resp.setStatus(HttpStatus.OK);
        resp.setSuccess(true);
        return new ResponseEntity<>(resp,HttpStatus.OK);
    }

    // 🚨 Get low stock products
    @GetMapping("/low-stock")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<StockDto>> getLowStockProducts(@RequestParam int threshold) {
        return new ResponseEntity<>(stockService.getLowStockProducts(threshold), HttpStatus.OK);
    }

    // 🧮 Auto update after sales
    @PostMapping("/decrease/{productId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<Void> decreaseStockAfterSale(@PathVariable String productId, @RequestParam int quantitySold) {
        stockService.decreaseStockAfterSale(productId, quantitySold);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // 🔄 Refill stock
    @PostMapping("/restock/{productId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<StockDto> restockProduct(@PathVariable String productId, @RequestParam int quantityToAdd) {
        return new ResponseEntity<>(stockService.restockProduct(productId, quantityToAdd), HttpStatus.OK);
    }
}

