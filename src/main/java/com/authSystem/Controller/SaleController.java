package com.authSystem.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.authSystem.Dtos.CustomerDto;
import com.authSystem.Dtos.SaleDto;
import com.authSystem.Service.SaleService;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    @Autowired
    private SaleService saleService;

    // ➕ Create a new sale (Handled by Salesperson/Admin)
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<SaleDto> createSale(@RequestBody SaleDto saleDto) {
        SaleDto createdSale = saleService.createSale(saleDto);
        return ResponseEntity.ok(createdSale);
    }

    // 🔍 Get sale by ID
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @GetMapping("/{saleId}")
    public ResponseEntity<SaleDto> getSaleById(@PathVariable String saleId) {
        SaleDto sale = saleService.getSaleById(saleId);
        return ResponseEntity.ok(sale);
    }

    // 📄 Get all sales
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping
    public ResponseEntity<List<SaleDto>> getAllSales() {
        List<SaleDto> sales = saleService.getAllSales();
        return ResponseEntity.ok(sales);
    }

    // 📅 Get sales by date range
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/date-range")
    public ResponseEntity<List<SaleDto>> getSalesByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        List<SaleDto> sales = saleService.getSalesByDateRange(startDate, endDate);
        return ResponseEntity.ok(sales);
    }

    // 🧾 Generate invoice for a sale
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @GetMapping("/{saleId}/invoice")
    public ResponseEntity<SaleDto> generateInvoice(@PathVariable String saleId) {
        SaleDto invoice = saleService.generateInvoice(saleId);
        return ResponseEntity.ok(invoice);
    }
    
    // 👤 Create a new customer manually
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @PostMapping("/create-Customer")
    public ResponseEntity<CustomerDto> createCustomer(@RequestBody CustomerDto dto) {
        CustomerDto createdCustomer = saleService.createCustomer(dto);
        return ResponseEntity.ok(createdCustomer);
    }

    // 🔍 Get customer by email or phone
    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @GetMapping("/search-customer")
    public ResponseEntity<CustomerDto> getCustomerByEmailOrPhone(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phone) {
        CustomerDto customer = saleService.getCustomerByEmailOrPhone(email, phone);
        return ResponseEntity.ok(customer);
    }
}

