# 🚗 Gallerist Application

Gallerist Application, bir **galericilik sistemi** için geliştirilmiş **Spring Boot tabanlı backend uygulamasıdır**.  
Uygulama; kullanıcı yönetimi, JWT tabanlı kimlik doğrulama, araç–müşteri–galerici ilişkileri, hesap yönetimi ve döviz kuru entegrasyonu gibi temel işlevleri içerir.

---

## 📌 Özellikler

- 🔐 **JWT Authentication & Refresh Token**
- 👤 Kullanıcı kayıt ve giriş işlemleri
- 🚘 Araç, galerici ve müşteri yönetimi
- 💳 Hesap (Account) yönetimi
- 🌍 **TCMB / EVDS** üzerinden döviz kuru verisi çekme
- 🧾 DTO tabanlı katmanlı mimari
- 🛡️ Spring Security ile stateless güvenlik yapısı
- 📦 RESTful API mimarisi

---

## 🧱 Kullanılan Teknolojiler

- Java
- Spring Boot 
- Spring Security
- Spring Data JPA (Hibernate)
- PostgreSQL
- JWT (Access Token & Refresh Token)
- Maven
- Lombok
- Jackson

---

## 🏗️ Proje Mimarisi

```text
com.irfankara
 ├── config        -> Security & application config
 ├── controller    -> REST API controller katmanı
 ├── service       -> Business logic
 ├── repository    -> JPA repository'ler
 ├── dto           -> Request / Response DTO'ları
 ├── jwt           -> JWT token & filter işlemleri
 ├── handler       -> Global exception handling
 ├── enums         -> Enum tanımları
 └── utils         -> Yardımcı sınıflar
