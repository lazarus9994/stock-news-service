package com.stocknews.news.repository;

import com.stocknews.news.model.News;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NewsRepository extends JpaRepository<News, Long> {

    Optional<News> findByExternalId(String externalId);

    Optional<News> findByUrl(String url);

    List<News> findByStockOrderByPublishedAtDesc(String stock);
}
