package com.stocknews.client;

import com.stocknews.config.FeignConfig;
import com.stocknews.web.dto.NewsDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "stockapp",
        url = "${stockapp.base-url}",
        configuration = FeignConfig.class
)

public interface StockAppClient {

    @GetMapping("/api/stocks/codes")
    List<String> getAllStockCodes();

    @PostMapping("/api/news/receive")
    void pushNews(@RequestBody List<NewsDto> news);
}
