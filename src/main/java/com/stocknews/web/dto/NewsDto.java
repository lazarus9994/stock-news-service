package com.stocknews.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class NewsDto {
    private String stockCode;
    private String headline;
    private String content;
    private String url;
    private String source;
    private LocalDateTime publishedAt;
    private String externalId;
}
