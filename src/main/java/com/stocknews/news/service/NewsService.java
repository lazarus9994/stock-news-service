package com.stocknews.news.service;

import com.stocknews.web.dto.NewsDto;
import com.stocknews.news.model.News;
import com.stocknews.news.repository.NewsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsRepository newsRepository;

    /**
     * Записва новина, ако не е записана вече.
     */
    public boolean saveIfNotExists(NewsDto dto, String stock) {

        // Ако имаш externalId → ползвай него за дублиране
        if (dto.getExternalId() != null &&
                newsRepository.findByExternalId(dto.getExternalId()).isPresent()) {
            return false;
        }

        // Ако няма externalId → fallback: проверка по URL
        if (dto.getUrl() != null &&
                newsRepository.findByUrl(dto.getUrl()).isPresent()) {
            return false;
        }

        News news = News.builder()
                .stock(stock)
                .headline(dto.getHeadline())
                .content(dto.getContent())
                .source(dto.getSource())
                .url(dto.getUrl())
                .externalId(dto.getExternalId() != null ? dto.getExternalId() : dto.getUrl())
                .publishedAt(dto.getPublishedAt())
                .scrapedAt(LocalDateTime.now())
                .build();

        newsRepository.save(news);
        return true;
    }

    public List<News> getNewsForStock(String stock) {
        return newsRepository.findByStockOrderByPublishedAtDesc(stock);
    }
}
