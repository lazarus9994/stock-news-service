package com.stocknews.service;

import com.stocknews.client.StockAppClient;
import com.stocknews.web.dto.NewsDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class NewsPushService {

    private final StockAppClient stockAppClient;

    public void pushNews(List<NewsDto> news) {
        try {
            stockAppClient.pushNews(news);
            log.info("📨 Successfully pushed {} news items", news.size());
        } catch (Exception e) {
            log.error("❌ Failed to push news to StockApp: {}", e.getMessage());
        }
    }
}
