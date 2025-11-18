package com.stocknews.web;

import com.stocknews.news.model.News;
import com.stocknews.news.service.NewsService;
import com.stocknews.service.NewsScraperService;
import com.stocknews.web.dto.NewsDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
public class NewsRestController {

    private final NewsService newsService;
    private final NewsScraperService scraperService;

    // 🔹 StockApp изпраща новини към микросървиса (ако има push)
    @PostMapping("/receive")
    public String receiveNews(@RequestBody List<NewsDto> newsList) {

        int saved = 0;
        for (NewsDto dto : newsList) {
            if (newsService.saveIfNotExists(dto, dto.getStockCode())) {
                saved++;
            }
        }

        return "Saved " + saved + " news items.";
    }

    @GetMapping("/test/{stock}")
    public List<NewsDto> testScrape(@PathVariable String stock) {
        return scraperService.fetchNewsForStock(stock);
    }


    // 🔹 StockApp чете новини от микросървиса
    @GetMapping("/{stock}")
    public List<News> getNews(@PathVariable String stock) {
        return newsService.getNewsForStock(stock);
    }
}
