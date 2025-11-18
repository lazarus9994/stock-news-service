package com.stocknews.parser;

import com.stocknews.web.dto.NewsDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Slf4j
@Component
public class NewsParser {

    private static final DateTimeFormatter[] POSSIBLE_FORMATS = new DateTimeFormatter[]{
            DateTimeFormatter.ISO_OFFSET_DATE_TIME,
            DateTimeFormatter.ISO_DATE_TIME,
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
    };

    public NewsDto parse(String stock, Map<String, Object> item) {
        NewsDto dto = new NewsDto();
        dto.setStockCode(stock);

        dto.setHeadline(clean(item.get("title")));
        dto.setContent(clean(item.get("description")));
        dto.setUrl(clean(item.get("url")));
        dto.setSource(clean(item.get("source")));

        dto.setPublishedAt(parseDate(item.get("published_at")));
        dto.setExternalId(extractExternalId(item));

        return dto;
    }

    private String clean(Object value) {
        if (value == null) return null;
        return value.toString()
                .replaceAll("<.*?>", "") // премахва HTML тагове
                .trim();
    }

    private LocalDateTime parseDate(Object dateObj) {
        if (dateObj == null) return LocalDateTime.now();

        String dateStr = dateObj.toString();

        for (DateTimeFormatter f : POSSIBLE_FORMATS) {
            try {
                return OffsetDateTime.parse(dateStr, f).toLocalDateTime();
            } catch (Exception ignored) {}

            try {
                return LocalDateTime.parse(dateStr, f);
            } catch (Exception ignored) {}
        }

        log.warn("⚠ Could not parse date '{}', fallback to now()", dateStr);
        return LocalDateTime.now();
    }

    private String extractExternalId(Map<String, Object> item) {
        // MarketAux често връща поле "id", понякога "uuid"
        if (item.containsKey("id")) return clean(item.get("id"));
        if (item.containsKey("uuid")) return clean(item.get("uuid"));
        return clean(item.get("url")); // fallback
    }
}
