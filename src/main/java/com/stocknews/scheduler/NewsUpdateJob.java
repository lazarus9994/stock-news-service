package com.stocknews.scheduler;

import com.stocknews.client.StockAppClient;
import com.stocknews.web.dto.NewsDto;
import com.stocknews.news.service.NewsService;
import com.stocknews.service.NewsScraperService;
import com.stocknews.service.NewsPushService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class NewsUpdateJob {

    private final StockAppClient stockAppClient;
    private final NewsScraperService scraperService;
    private final NewsService newsService;
    private final NewsPushService pushService;

    @Scheduled(cron = "0 0 * * * *") // every hour
    public void updateNews() {

        log.info("🔍 Running hourly news update...");

        // 1) Удряме основното приложение → връща всички stock code-ове
        List<String> stocks;
        try {
            stocks = stockAppClient.getAllStockCodes();
        } catch (Exception e) {
            log.error("❌ Could not fetch stock list from StockApp: {}", e.getMessage());
            return;
        }

        log.info("📦 {} stocks loaded from StockApp", stocks.size());

        for (String code : stocks) {

            log.info("➡ Fetching news for {}", code);

            List<NewsDto> scraped = scraperService.fetchNewsForStock(code);

            if (scraped.isEmpty()) {
                log.info("ℹ No news found for {}", code);
                continue;
            }

            List<NewsDto> newlySaved = new ArrayList<>();

            // 2) Записваме локално (само новите)
            for (NewsDto dto : scraped) {
                boolean isNew = newsService.saveIfNotExists(dto, code);
                if (isNew) {
                    newlySaved.add(dto);
                }
            }

            if (newlySaved.isEmpty()) {
                log.info("✔ No new news for {}", code);
                continue;
            }

            log.info("🆕 {} NEW news detected for {}", newlySaved.size(), code);

            // 3) Push само на новите новини към StockApp
            try {
                pushService.pushNews(newlySaved);
                log.info("📨 Pushed {} new news items for {}", newlySaved.size(), code);
            } catch (Exception pushEx) {
                log.error("❌ Failed pushing news to StockApp for {}: {}", code, pushEx.getMessage());
            }
        }

        log.info("🏁 News update job completed.");
    }
}
