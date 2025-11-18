package com.stocknews.news.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "news")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stock;              // AAPL, TSLA, etc.
    private String headline;

    @Column(length = 5000)
    private String content;

    private String source;             // сайтът или API-то
    private String url;

    private LocalDateTime publishedAt;
    private LocalDateTime scrapedAt;

    @Column(unique = true)
    private String externalId;         // ID от външния API (ако има)
}

