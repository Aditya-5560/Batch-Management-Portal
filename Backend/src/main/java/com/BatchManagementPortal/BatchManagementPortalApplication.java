/*
 * File Name        : BatchManagementPortalApplication.java
 * Description      : Entry point for the Batch Management Portal Spring Boot application.
 * Author           : Aditya Salunkhe
 * Input            : Command-line arguments (optional)
 * Output           : Starts the embedded web server and Spring application context
 * Algorithm        : Bootstraps Spring Boot auto-configuration and component scanning.
 * Time Complexity  : O(1) startup initialization
 * Space Complexity : O(1)
 */

package com.BatchManagementPortal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BatchManagementPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(BatchManagementPortalApplication.class, args);
    }
}

