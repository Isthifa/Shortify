# Shortify
Shortify - A Simple URL Shortener in Spring Boot


# 🔗 Shortify - A Simple URL Shortener

A simple **URL Shortener** built with **Spring Boot**.  
This project takes a long URL and generates a unique short code that can be used to redirect back to the original URL.

---

## ✨ Features
- Shorten any long URL into a 6-character short code
- Redirect short links to the original URL
- Retrieve original URL from a short code
- In-memory storage using HashMap (no database needed)
- Simple REST API with JSON support

---
## 📸 Snapshots

### 🔗 Home Page
<img width="1222" height="624" alt="image" src="https://github.com/user-attachments/assets/462dcdbe-14e8-4d1b-aa7a-4848c62e49b9" />

## ⚙️ Tech Stack
- **Java 17+**
- **Spring Boot 3**
- **Lombok**
- **Maven**

---

## 📌 API Endpoints

### 1️⃣ Shorten URL
**POST** `/api/v1/shorten`

## 📂 Project Structure

src/main/java/com/isthifa/urlshortner  
│── controller/              # REST Controllers  
│── dto/                     # Data Transfer Objects  
│── service/                 # Service Interfaces  
│── service/implementation/  # Service Implementations  
│── utils/                   # URL encoding/decoding logic  
