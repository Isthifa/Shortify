package com.isthifa.urlshortner.service;

import com.isthifa.urlshortner.dto.ShortenerReposeDTO;

import java.net.http.HttpClient;

public interface UrlShortingService {

    ShortenerReposeDTO shortenUrl(String originalUrl);

    String getOriginalUrl(String shortUrl);

    String getRedirect(String shortUrl);
}
