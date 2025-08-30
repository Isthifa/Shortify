package com.isthifa.urlshortner.utils;

import org.springframework.stereotype.Component;

@Component
public class Shortener {

    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final long BASE = ALPHABET.length();
    private static final long SHORT_URL_LENGTH = 6;

    public static String encode(long id) {
        StringBuilder shortUrl = new StringBuilder();
        while (id > 0) {
            shortUrl.append(ALPHABET.charAt((int)(id % BASE)));
            id /= BASE;
        }
        while (shortUrl.length() < SHORT_URL_LENGTH) {
            shortUrl.append('a');
        }
        return shortUrl.reverse().toString();
    }

    public static long decode(String shortUrl) {
        long id = 0;
        for (char c : shortUrl.toCharArray()) {
            id = id * BASE + ALPHABET.indexOf(c);
        }
        return id;
    }
}
