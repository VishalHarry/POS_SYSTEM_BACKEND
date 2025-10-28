package com.authSystem.ServiceImp;

import com.authSystem.Service.DashboardService;


import com.authSystem.Dtos.DashboardSummaryDto;
import com.authSystem.Dtos.ProductDto;
import com.authSystem.Dtos.SalesReportDto;
import com.authSystem.Dtos.TopSellingProductDto;
import com.authSystem.Entity.Product;
import com.authSystem.Entity.Sale;
import com.authSystem.Entity.Stock;
import com.authSystem.Entity.StockLogs;
import com.authSystem.repos.ProductRepo;
import com.authSystem.repos.SaleRepo;
import com.authSystem.repos.StockLogRepo;
import com.authSystem.repos.StockRepo;
import com.authSystem.Service.DashboardService;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImp implements DashboardService {

    @Autowired
    private SaleRepo saleRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private StockRepo stockRepo;

    @Autowired
    private StockLogRepo stockLogRepo;

    @Autowired
    private ModelMapper modelMapper;

    // 🔹 Overall Dashboard Summary
    @Override
    public DashboardSummaryDto getDashboardSummary() {
        int totalProducts = productRepo.findAll().size();
        int lowStock = (int) stockRepo.findAll().stream()
                .filter(stock -> stock.isLowStockAlert()).count();
        double totalRevenue = saleRepo.findAll().stream()
                .mapToDouble(Sale::getTotalAmount).sum();
        int totalSales = saleRepo.findAll().size();

        DashboardSummaryDto dto = new DashboardSummaryDto();
        dto.setTotalProducts(totalProducts);
        dto.setLowStockCount(lowStock);
        dto.setTotalRevenue(totalRevenue);
        dto.setTotalSales(totalSales);
        return dto;
    }

    // 🔹 Sales report in date range
    @Override
    public List<SalesReportDto> getSalesReport(LocalDate startDate, LocalDate endDate) {
        return saleRepo.findAll().stream()
                .filter(sale -> !sale.getSaleDate().toLocalDate().isBefore(startDate)
                        && !sale.getSaleDate().toLocalDate().isAfter(endDate))
                .map(sale -> modelMapper.map(sale, SalesReportDto.class))
                .collect(Collectors.toList());
    }

    // 🔹 Top Selling Products
    @Override
    public List<TopSellingProductDto> getTopSellingProducts() {
        List<Product> products = productRepo.findAll();
        return products.stream()
                .map(product -> {
                    TopSellingProductDto dto = new TopSellingProductDto();
                    dto.setProductDto(modelMapper.map(product, ProductDto.class));
                    int totalSold = saleRepo.findAll().stream()
                            .flatMap(sale -> sale.getItems().stream())
                            .filter(item -> item.getProduct().getProductId().equals(product.getProductId()))
                            .mapToInt(item -> item.getQuantity()).sum();
                    dto.setTotalSold(totalSold);
                    return dto;
                })
                .sorted(Comparator.comparingInt(TopSellingProductDto::getTotalSold).reversed())
                .limit(10)
                .collect(Collectors.toList());
    }

    // 🔹 Low Stock Products
    @Override
    public List<TopSellingProductDto> getLowStockProducts(int threshold) {
        return stockRepo.findAll().stream()
                .filter(stock -> stock.getQuantity() <= threshold)
                .map(stock -> {
                    TopSellingProductDto dto = new TopSellingProductDto();
                    dto.setProductDto(modelMapper.map(stock.getProduct(),ProductDto.class));
                    dto.setTotalSold(stock.getQuantity());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // 🔹 Total Revenue in period
    @Override
    public double getTotalRevenue(LocalDate startDate, LocalDate endDate) {
        return saleRepo.findAll().stream()
                .filter(sale -> !sale.getSaleDate().toLocalDate().isBefore(startDate)
                        && !sale.getSaleDate().toLocalDate().isAfter(endDate))
                .mapToDouble(Sale::getTotalAmount).sum();
    }

    // 🔹 Total Sales Count in period
    @Override
    public int getTotalSalesCount(LocalDate startDate, LocalDate endDate) {
        return (int) saleRepo.findAll().stream()
                .filter(sale -> !sale.getSaleDate().toLocalDate().isBefore(startDate)
                        && !sale.getSaleDate().toLocalDate().isAfter(endDate))
                .count();
    }

    // 🔹 Total products in inventory
    @Override
    public int getTotalProductsCount() {
        return productRepo.findAll().size();
    }

    // 🔹 Total low stock count
    @Override
    public int getLowStockCount() {
        return (int) stockRepo.findAll().stream()
                .filter(Stock::isLowStockAlert)
                .count();
    }
}

