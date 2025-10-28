package com.authSystem.Service;

import java.util.List;

import com.authSystem.Dtos.StockLogDto;

public interface StockLogService {
	
	  // ➕ Add log for stock update
    StockLogDto addStockLog(String stockId, StockLogDto logDto);

    // 🔍 Get all logs for a specific stock
    List<StockLogDto> getLogsByStock(String stockId);

    // 🔍 Get all logs
    List<StockLogDto> getAllLogs();

    // 📅 Filter logs by type (IN, OUT, DAMAGE, etc.)
    List<StockLogDto> getLogsByType(String type);

    // 📆 Filter logs by date range
    List<StockLogDto> getLogsByDateRange(String startDate, String endDate);

}
