package com.example.controller;

import com.example.service.MongoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/mongo")
public class MongoController {

    @Autowired
    private MongoService mongoService;

    @GetMapping("/stats/{dbName}")
    public Map<String, Object> getStats(@PathVariable String dbName) {
        return mongoService.getStats(dbName);
    }
}
