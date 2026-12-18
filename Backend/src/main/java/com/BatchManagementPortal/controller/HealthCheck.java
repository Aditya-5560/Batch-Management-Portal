/*
 * File Name        : HealthCheck.java
 * Description      : Exposes a health check endpoint to verify that the application is live.
 * Author           : Aditya Salunkhe
 * Input            : HTTP GET request to /check
 * Output           : Plain text status message confirming service availability
 * Algorithm        : Direct controller handler returning a static availability string.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

package com.BatchManagementPortal.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class HealthCheck {

    @GetMapping("/check")
    public String checkHealth() {
        return "Batch Management Portal is Live";
    }
}

