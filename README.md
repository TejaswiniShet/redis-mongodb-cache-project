## 🧩 1. Overview

This project demonstrates how Redis is used as a **Level-1 cache** to improve performance while fetching MongoDB database statistics.

Instead of always hitting MongoDB, the application:

1️⃣ Checks Redis first  
2️⃣ If data exists → returns from cache (fast)  
3️⃣ If not → queries MongoDB, stores the result in Redis, and then returns it

This reduces database load and speeds up responses.

---

## 🎯 2. Problem Statement

### ❌ Without Redis
- Every request goes to MongoDB
- Repeated database queries
- Slow responses
- Higher system load

### ✅ With Redis
- Frequently requested data is stored in memory
- Very fast responses
- Fewer MongoDB hits
- Better scalability

---

## 🏗 3. Architecture

### 🔎 High-Level View
Users → Website → Backend → Redis → MongoDB

### 🧠 Detailed Flow (Auto-generated diagram)

```mermaid
flowchart LR

A[User / Browser] --> B[Thymeleaf UI]
B --> C[Spring Controller]
C --> D[Service Layer]

D -->|Check cache| E[Redis Cache]

E -->|Cache Hit| F[Return Data from Redis]

E -->|Cache Miss| G[MongoDB]
G --> H[Store result in Redis]
H --> I[Return Data to UI]
F --> I
````

---

## 🔄 4. How the Application Works (Step-By-Step)

1️⃣ User enters a database name on the webpage<br>
2️⃣ Controller receives request<br>
3️⃣ Service builds cache key:

```
mongoStats:<dbName>
```

4️⃣ Service checks Redis<br>
5️⃣ If found → return from Redis<br>
6️⃣ If not found:

- Query MongoDB  
- Calculate stats  
- Save to Redis  

7️⃣ UI displays:

- Database name  
- Total collections  
- Database size  
- Document count + size (side-by-side)  
- Source (MongoDB / Redis Cache)


---

## 🧩 5. Features

✔ Redis as Level-1 cache<br>
✔ Reduced MongoDB load<br>
✔ Faster query execution<br>
✔ User-friendly Thymeleaf UI<br>
✔ Transparent cache indicator (Redis / MongoDB)<br>
✔ Stats visualization table<br>

---

## 🛠 6. Technologies Used

* Java
* Spring Boot
* Redis
* MongoDB
* Thymeleaf
* Maven

---

## ▶️ 7. How to Run the Project

### 1️⃣ Start Redis

```bash
redis-server
```

### 2️⃣ Start MongoDB

Make sure MongoDB service is running.

### 3️⃣ Run Spring Boot Application

From IDE or terminal:

```bash
mvn spring-boot:run
```

### 4️⃣ Open in Browser

```
http://localhost:8080/
```

Enter database name → View stats.

---

## 📚 8. What I Learned

✔ Concept of caching<br>
✔ Why databases should not be overloaded<br>
✔ Redis integration with Spring Boot<br>
✔ Difference between cache hit vs DB hit<br>
✔ Presenting backend data clearly on UI<br>

---

## 🚀 9. Future Enhancements

* Add cache expiry (TTL)
* Add refresh button
* Logging & monitoring
* Docker support

---

## ✅ Summary

> This project shows how Redis improves performance by reducing repeated MongoDB calls and serving data faster through caching.


