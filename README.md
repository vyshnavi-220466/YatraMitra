# YatraMitra – AI-Powered Multilingual Voice Assistant for Godavari Pushkaralu 2027

**Target Event:** Andhra Pradesh Godavari Adi Pushkaralu 2027 (26 June 2027 – 7 July 2027)  
**Primary Location:** Rajamahendravaram & Kovvur, East Godavari, Andhra Pradesh  
**Official Reference:** East Godavari District Administration & Rajamahendravaram Municipal Corporation

---

## Architecture Overview
- **Frontend (`frontend/`):** Responsive Saffron/Maroon/Cream/Gold HTML5 + Tailwind CSS + JavaScript + Leaflet Map + Web Speech API (STT/TTS) + Service Worker (`sw.js`) Offline Kit.
- **Backend (`backend/`):** Java 17 + Spring Boot 3.2 (Maven), Spring Data JPA, Spring Security (Role-based `ADMIN` / `STAFF` auth), Jakarta Validation, Global Exception Handling, Google Gemini REST integration with verified-DB fallback.
- **Database (`database/`):** MySQL 8 schema (`schema.sql`) and seed records (`seed_data.sql`) covering all 9 tables: `users`, `ghats`, `facilities`, `transport_locations`, `crowd_updates`, `emergency_requests`, `lost_and_found_reports`, `faqs`, and `festival_info`.

---

## Environment Variables
Keep all API keys and secrets in environment variables (never hardcode keys):
```bash
export MYSQL_URL="jdbc:mysql://localhost:3306/yatramitra_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata"
export MYSQL_USERNAME="root"
export MYSQL_PASSWORD="your_mysql_password"
export GEMINI_API_KEY="your_google_gemini_api_key"
export BHASHINI_API_KEY="optional_bhashini_key"
export SARVAM_API_KEY="optional_sarvam_key"
```

---

## Exact Setup & Execution Commands

### 1. Initialize MySQL Database
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/seed_data.sql
```

### 2. Build & Run Spring Boot Backend
```bash
cd backend
mvn clean spring-boot:run
```
Backend API runs at `http://localhost:8080/api`.

### 3. Launch Frontend (with Service Worker Offline Support)
```bash
cd frontend
python3 -m http.server 5500
```
Open `http://localhost:5500` in Chrome or Edge.

---

## Hackathon Demo Walkthrough
1. Open **YatraMitra** (`http://localhost:5500` or directly open `frontend/index.html`).
2. Switch language to **Telugu (`తెలుగు`)** in the top bar.
3. Tap the large **Microphone** button (or any Telugu quick question chip) and hear the Telugu voice reply with Repeat/Pause/Stop controls.
4. Open **Ghats** and **Navigation** to view Pushkar Ghat, Gowthami Ghat, Kotilingala Ghat, and directions from Rajamahendravaram Railway Station.
5. Check **Crowd Info** (labeled `DEMO DATA`) and note the automatic alternative ghat recommendation.
6. Open **Emergency** -> find medical centers -> submit a Lost Person or Emergency Request.
7. Open **Staff Portal** (`admin@yatramitra.gov.in` / `admin123`), view the submitted ticket, update its status, and adjust a ghat's crowd level to see live synchronization.
