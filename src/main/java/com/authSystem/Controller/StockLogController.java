package com.authSystem.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.authSystem.Dtos.StockLogDto;
import com.authSystem.Service.StockLogService;

@RestController
@RequestMapping("/api/stock/logs")
public class StockLogController {

    @Autowired
    private StockLogService stockLogService;

    // ➕ Add a stock log
    @PostMapping("/{stockId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<StockLogDto> addStockLog(@PathVariable String stockId, @RequestBody StockLogDto dto) {
        return new ResponseEntity<>(stockLogService.addStockLog(stockId, dto), HttpStatus.CREATED);
    }

    // 🔍 Get logs for a specific stock
    @GetMapping("/by-stock/{stockId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<StockLogDto>> getLogsByStock(@PathVariable String stockId) {
        return new ResponseEntity<>(stockLogService.getLogsByStock(stockId), HttpStatus.OK);
    }

    // 🔍 Get all logs
    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<StockLogDto>> getAllLogs() {
        return new ResponseEntity<>(stockLogService.getAllLogs(), HttpStatus.OK);
    }

    // 📅 Filter logs by type
    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<StockLogDto>> getLogsByType(@PathVariable String type) {
        return new ResponseEntity<>(stockLogService.getLogsByType(type), HttpStatus.OK);
    }

    // 📆 Filter logs by date range
    @GetMapping("/date-range")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    public ResponseEntity<List<StockLogDto>> getLogsByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        return new ResponseEntity<>(stockLogService.getLogsByDateRange(startDate, endDate), HttpStatus.OK);
    }
}

