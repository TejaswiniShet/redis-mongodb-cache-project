package com.example.service;

import com.mongodb.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MongoService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public Map<String, Object> getStats(String dbName) {

        String cacheKey = "mongoStats:" + dbName;

        // 1️⃣ CHECK REDIS FIRST
        Object cachedData = redisTemplate.opsForValue().get(cacheKey);
        if (cachedData != null) {
            System.out.println("📌 Returning data from Redis Cache");

            Map<String, Object> cachedResponse =
                    (Map<String, Object>) cachedData;

            // 🔥 ADD SOURCE INFO
            cachedResponse.put("source", "Redis Cache");

            return cachedResponse;
        }

        System.out.println("⛔ Cache miss. Fetching from MongoDB...");

        // 2️⃣ FETCH FROM MONGODB
        MongoClient client = new MongoClient("localhost", 27017);
        MongoDatabase database = client.getDatabase(dbName);

        Map<String, Object> response = new LinkedHashMap<>();

        List<String> collections =
                database.listCollectionNames().into(new ArrayList<>());

        Map<String, Long> documentCounts = new LinkedHashMap<>();
        Map<String, Double> collectionSizesKB = new LinkedHashMap<>();

        for (String col : collections) {

            MongoCollection<Document> collection =
                    database.getCollection(col);

            long count = collection.countDocuments();
            documentCounts.put(col, count);

            Document stats =
                    database.runCommand(new Document("collStats", col));

            Number sizeNumber = (Number) stats.get("size");
            long sizeBytes = sizeNumber.longValue();

            double sizeKB = Math.round((sizeBytes / 1024.0) * 100.0) / 100.0;
            collectionSizesKB.put(col, sizeKB);
        }

        Document dbStats =
                database.runCommand(new Document("dbStats", 1));

        Number dbSizeNumber = (Number) dbStats.get("dataSize");
        long dbSizeBytes = dbSizeNumber.longValue();

        double dbSizeKB =
                Math.round((dbSizeBytes / 1024.0) * 100.0) / 100.0;

        response.put("database", dbName);
        response.put("totalCollections", collections.size());
        response.put("documentsPerCollection", documentCounts);
        response.put("databaseSizeKB", dbSizeKB);
        response.put("sizePerCollectionKB", collectionSizesKB);

        // 🔥 ADD SOURCE INFO
        response.put("source", "MongoDB");

        client.close();

        // 3️⃣ SAVE TO REDIS
        redisTemplate.opsForValue().set(cacheKey, response);
        System.out.println("✅ Saved result to Redis cache.");

        return response;
    }
}
