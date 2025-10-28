package com.authSystem.Service;



import java.util.List;

import com.authSystem.Dtos.CustomerDto;
import com.authSystem.Dtos.SaleDto;

public interface SaleService {

    // ➕ Create a new sale with sale items
    SaleDto createSale(SaleDto saleDto);

    // 🔍 Get a single sale by ID
    SaleDto getSaleById(String saleId);

    // 📄 Get all sales
    List<SaleDto> getAllSales();

    // 📅 Get sales by date range
    List<SaleDto> getSalesByDateRange(String startDate, String endDate);

    // 🧾 Generate invoice for a sale (PDF/JSON optional)
    SaleDto generateInvoice(String saleId);
    
    // 👤 Create a new customer manually
    CustomerDto createCustomer(CustomerDto dto);

    // 🔍 Get customer by email or phone
    CustomerDto getCustomerByEmailOrPhone(String email, String phone);
    CustomerDto getCustomerById(String customerId);


}
