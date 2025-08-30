package com.isthifa.urlshortner.controller;

import com.isthifa.urlshortner.dto.ShortenerReposeDTO;
import com.isthifa.urlshortner.dto.ShortenerRequestDTO;
import com.isthifa.urlshortner.service.UrlShortingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/v1")
public class ShortenerController {

    private static final Logger log = LoggerFactory.getLogger(ShortenerController.class);

    private final UrlShortingService urlShortingService;

    public ShortenerController(UrlShortingService urlShortingService) {
        this.urlShortingService = urlShortingService;
    }

    @GetMapping("/")
    public String index() {
        return "index"; // Returns the `index.html` template
    }

    @PostMapping("/shorten")
    @ResponseBody
    public ShortenerReposeDTO shortenUrl(@RequestBody ShortenerRequestDTO original) {
        ShortenerReposeDTO shortenerReposeDTO = urlShortingService.shortenUrl(original.originalUrl());
        return shortenerReposeDTO; // Returns JSON response
    }

    @GetMapping("/original")
    @ResponseBody
    public String getOriginalUrl(@RequestParam String shortUrl) {
        return urlShortingService.getOriginalUrl(shortUrl); // Returns original URL
    }

    @GetMapping("/redirect/{shortUrl}")
    public String redirectToOriginalUrl(@PathVariable String shortUrl) {
        String originalUrl = urlShortingService.getRedirect(shortUrl);
        log.info("Redirecting to: {}", originalUrl);
        return "redirect:" + originalUrl; // Redirects to the original URL
    }
}
