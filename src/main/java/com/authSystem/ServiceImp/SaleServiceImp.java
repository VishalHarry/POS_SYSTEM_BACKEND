package com.authSystem.ServiceImp;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.authSystem.Dtos.CustomerDto;
import com.authSystem.Dtos.SaleDto;
import com.authSystem.Service.SaleService;



import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.authSystem.Dtos.SaleDto;
import com.authSystem.Dtos.SaleItemDto;
import com.authSystem.Entity.Sale;
import com.authSystem.Entity.SaleItem;
import com.authSystem.Entity.Stock;
import com.authSystem.Entity.Customer;
import com.authSystem.Entity.Product;
import com.authSystem.Exceptions.ProductNotFoundException;
import com.authSystem.Exceptions.SaleNotFoundException;
import com.authSystem.Exceptions.StockNotFoundException;
import com.authSystem.Service.SaleService;
import com.authSystem.Service.StockService;
import com.authSystem.repos.CustomerRepo;
import com.authSystem.repos.ProductRepo;
import com.authSystem.repos.SaleRepo;
import com.authSystem.repos.SaleItemRepo;
import com.authSystem.repos.StockRepo;

@Service
public class SaleServiceImp implements SaleService {

    @Autowired
    private SaleRepo saleRepo;

    @Autowired
    private SaleItemRepo saleItemRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private StockRepo stockRepo;

    @Autowired
    private StockService stockService;

    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CustomerRepo customerRepo;

    // ➕ Create a Sale
    @Override
    public SaleDto createSale(SaleDto saleDto) {

        Customer customer = null;

        // 1️⃣ If customerId is provided → fetch by ID
        if (saleDto.getCustomerId() != null) {
            customer = customerRepo.findById(saleDto.getCustomerId())
                    .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + saleDto.getCustomerId()));
        }
        // 2️⃣ Else check by email or phone
        else {
            customer = customerRepo.findByEmail(saleDto.getCustomerEmail())
                    .or(() -> customerRepo.findByPhone(saleDto.getCustomerPhone()))
                    .orElseGet(() -> {
                        // 3️⃣ Create new customer
                        Customer newCustomer = new Customer();
                        newCustomer.setName(saleDto.getCustomerName());
                        newCustomer.setEmail(saleDto.getCustomerEmail());
                        newCustomer.setPhone(saleDto.getCustomerPhone());
                        return customerRepo.save(newCustomer);
                    });
        }

        // 4️⃣ Create sale entity
        Sale sale = new Sale();
        sale.setSaleDate(LocalDateTime.now());
        sale.setHandledBy(saleDto.getHandledBy());
        sale.setTotalAmount(0.0);
        sale.setCustomer(customer);

        saleRepo.save(sale);

        // 5️⃣ Map to DTO for response
        SaleDto response = modelMapper.map(sale, SaleDto.class);
        response.setCustomerId(customer.getCustomerId());
        response.setCustomerName(customer.getName());
        response.setCustomerEmail(customer.getEmail());
        response.setCustomerPhone(customer.getPhone());

        return response;
    }
    @Override
    public SaleDto getSaleById(String saleId) {
        Sale sale = saleRepo.findById(saleId)
                .orElseThrow(() -> new SaleNotFoundException(saleId));

        // Convert Sale -> SaleDto
        SaleDto saleDto = modelMapper.map(sale, SaleDto.class);

        // 🧩 Populate customer details using customerId from SaleDto
        if (saleDto.getCustomerId() != null) {
            CustomerDto customerDto = getCustomerById(saleDto.getCustomerId());
            if (customerDto != null) {
                saleDto.setCustomerName(customerDto.getName());
                saleDto.setCustomerEmail(customerDto.getEmail());
                saleDto.setCustomerPhone(customerDto.getPhone());
            }
        }

        return saleDto;
    }

    @Override
    public List<SaleDto> getAllSales() {
        return saleRepo.findAll()
                .stream()
                .map(sale -> {
                    SaleDto dto = modelMapper.map(sale, SaleDto.class);

                    // Attach customer info via DTO
                    if (dto.getCustomerId() != null) {
                        CustomerDto customerDto = getCustomerById(dto.getCustomerId());
                        if (customerDto != null) {
                            dto.setCustomerName(customerDto.getName());
                            dto.setCustomerEmail(customerDto.getEmail());
                            dto.setCustomerPhone(customerDto.getPhone());
                        }
                    }

                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<SaleDto> getSalesByDateRange(String startDate, String endDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime start = LocalDateTime.parse(startDate, formatter);
        LocalDateTime end = LocalDateTime.parse(endDate, formatter);

        return saleRepo.findBySaleDateBetween(start, end)
                .stream()
                .map(sale -> {
                    SaleDto dto = modelMapper.map(sale, SaleDto.class);

                    if (dto.getCustomerId() != null) {
                        CustomerDto customerDto = getCustomerById(dto.getCustomerId());
                        if (customerDto != null) {
                            dto.setCustomerName(customerDto.getName());
                            dto.setCustomerEmail(customerDto.getEmail());
                            dto.setCustomerPhone(customerDto.getPhone());
                        }
                    }

                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public SaleDto generateInvoice(String saleId) {
        Sale sale = saleRepo.findById(saleId)
                .orElseThrow(() -> new SaleNotFoundException(saleId));

        SaleDto dto = modelMapper.map(sale, SaleDto.class);

        if (dto.getCustomerId() != null) {
            CustomerDto customerDto =getCustomerById(dto.getCustomerId());
            if (customerDto != null) {
                dto.setCustomerName(customerDto.getName());
                dto.setCustomerEmail(customerDto.getEmail());
                dto.setCustomerPhone(customerDto.getPhone());
            }
        }

        return dto;
    }

    
    @Override
    public CustomerDto createCustomer(CustomerDto dto) {
        Customer customer = new Customer();
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        Customer saved = customerRepo.save(customer);
        return modelMapper.map(saved, CustomerDto.class);
    }

    @Override
    public CustomerDto getCustomerByEmailOrPhone(String email, String phone) {
        Optional<Customer> customer = customerRepo.findByEmail(email);
        if (customer.isEmpty()) {
            customer = customerRepo.findByPhone(phone);
        }
        return customer.map(c -> modelMapper.map(c, CustomerDto.class)).orElse(null);
    }
    
    @Override
    public CustomerDto getCustomerById(String customerId) {
        // 🔍 Fetch the customer from DB or throw exception if not found
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customerId));

        // 🧩 Convert entity -> DTO
        return modelMapper.map(customer, CustomerDto.class);
    }

}

