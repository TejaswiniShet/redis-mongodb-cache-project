package com.example.controller;

import com.example.service.MongoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class UIController {

    @Autowired
    private MongoService mongoService;

    // Load page initially
    @GetMapping("/")
    public String home() {
        return "stats";
    }

    @GetMapping("/stats")
    public String showStats(
            @RequestParam(required = false) String dbName,
            Model model) {

        if (dbName != null && !dbName.trim().isEmpty()) {
            Map<String, Object> stats =
                    mongoService.getStats(dbName);

            model.addAttribute("stats", stats);
            model.addAttribute("dbName", dbName);
        }

        return "stats"; // stats.html
    }
}
