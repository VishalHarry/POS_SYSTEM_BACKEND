package com.authSystem.ServiceImp;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.authSystem.Dtos.StockLogDto;
import com.authSystem.Entity.Stock;
import com.authSystem.Entity.StockLogs;
import com.authSystem.Exceptions.StockNotFoundException;
import com.authSystem.repos.StockLogRepo;
import com.authSystem.repos.StockRepo;

@Service
public class StockLogService implements com.authSystem.Service.StockLogService {
	
	@Autowired
    private StockLogRepo stockLogRepo;

    @Autowired
    private StockRepo stockRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public StockLogDto addStockLog(String stockId, StockLogDto logDto) {
        Stock stock = stockRepo.findById(stockId)
                .orElseThrow(() -> new StockNotFoundException(stockId));

        StockLogs log = new StockLogs();
        log.setStock(stock);
        log.setQuantityChange(logDto.getQuantityChanged());
        log.setReason(logDto.getReason());
        log.setLodDate(LocalDateTime.now());
        log.setHandleBy(logDto.getHandledBy());
        log.setActionType(logDto.getActionType());

        StockLogs saved = stockLogRepo.save(log);
        return modelMapper.map(saved, StockLogDto.class);
    }

    // ✅ Get all logs for a specific stock
    @Override
    public List<StockLogDto> getLogsByStock(String stockId) {
        Stock stock = stockRepo.findById(stockId)
                .orElseThrow(() -> new StockNotFoundException(stockId));

        return stockLogRepo.findByStock(stock)
                .stream()
                .map(log -> modelMapper.map(log, StockLogDto.class))
                .collect(Collectors.toList());
    }

    // ✅ Get all logs
    @Override
    public List<StockLogDto> getAllLogs() {
        return stockLogRepo.findAll()
                .stream()
                .map(log -> modelMapper.map(log, StockLogDto.class))
                .collect(Collectors.toList());
    }

    // ✅ Get logs filtered by Action Type (e.g., "ADD", "SALE", "RESTOCK")
    @Override
    public List<StockLogDto> getLogsByType(String type) {
        return stockLogRepo.findByActionTypeIgnoreCase(type)
                .stream()
                .map(log -> modelMapper.map(log, StockLogDto.class))
                .collect(Collectors.toList());
    }

    // ✅ Get logs between date ranges
    @Override
    public List<StockLogDto> getLogsByDateRange(String startDate, String endDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

        LocalDateTime start = LocalDateTime.parse(startDate, formatter);
        LocalDateTime end = LocalDateTime.parse(endDate, formatter);

        return stockLogRepo.findByLodDateBetween(start, end)
                .stream()
                .map(log -> modelMapper.map(log, StockLogDto.class))
                .collect(Collectors.toList());
    }

}
