package com.isthifa.urlshortner.service.implemention;

import com.isthifa.urlshortner.controller.ShortenerController;
import com.isthifa.urlshortner.dto.ShortenerReposeDTO;
import com.isthifa.urlshortner.service.UrlShortingService;
import com.isthifa.urlshortner.utils.Shortener;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.net.http.HttpClient;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;

@Service
public class UrlShortingServiceImpl implements UrlShortingService {

    private final Shortener shortener;
    private static final Logger log = LoggerFactory.getLogger(UrlShortingServiceImpl.class);

    public UrlShortingServiceImpl(Shortener shortener) {
        this.shortener = shortener;
    }
     private final HashMap<Long, String> map = new HashMap<>();

    @Override
    public ShortenerReposeDTO shortenUrl(String originalUrl) {
        UUID id = UUID.randomUUID();
        long numericId = id.getMostSignificantBits() & Long.MAX_VALUE; // ensure non-negative
        log.info("Generated ID: {}", numericId);
        map.put(numericId, originalUrl);
        log.info(map.get(numericId));
        String shortUrl = Shortener.encode(numericId);
        return new ShortenerReposeDTO(shortUrl, originalUrl);
    }

    @Override
    public String getOriginalUrl(String shortUrl) {
        long id = Shortener.decode(shortUrl);
        String url = map.get(id);
        log.info("Retrieved URL: {}", url);
        return url;
    }

    @Override
    public String getRedirect(String shortUrl) {
        long id = Shortener.decode(shortUrl);
        String url = map.get(id);
        log.info("Redirecting to URL: {}", url);
        return url;
    }


}
