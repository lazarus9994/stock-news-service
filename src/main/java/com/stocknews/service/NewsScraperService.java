package com.stocknews.service;


import com.stocknews.web.dto.NewsDto;
import com.stocknews.parser.NewsParser;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class NewsScraperService {

    @Value("${newsapi.base-url}")
    private String baseUrl;

    @Value("${newsapi.token}")
    private String token;

    private final NewsParser newsParser;
    private final RestTemplate restTemplate = new RestTemplate();

    public List<NewsDto> fetchNewsForStock(String stockCode) {

        String url = baseUrl +
                "?symbols=" + stockCode +
                "&api_token=" + token +
                "&limit=10";

        log.info("🌐 Fetching news for {} -> {}", stockCode, url);

        Map<String, Object> response;

        try {
            response = restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            log.error("❌ FAILED request for {}: {}", stockCode, e.getMessage());
            return List.of();
        }

        if (response == null || !response.containsKey("data")) {
            log.warn("⚠ No data received for {}", stockCode);
            return List.of();
        }

        List<Map<String, Object>> rawNews =
                (List<Map<String, Object>>) response.getOrDefault("data", List.of());


        List<NewsDto> results = new ArrayList<>();

        for (Map<String, Object> item : rawNews) {
            try {
                NewsDto dto = newsParser.parse(stockCode, item);
                results.add(dto);
            } catch (Exception ex) {
                log.error("⚠ Failed to parse news item for {}: {}", stockCode, ex.getMessage());
            }
        }

        log.info("📰 {} news parsed for {}", results.size(), stockCode);
        return results;
    }
}
