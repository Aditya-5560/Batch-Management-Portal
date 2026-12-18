/*
 * File Name        : BatchEntryRepository.java
 * Description      : Spring Data MongoDB repository interface for BatchEntry CRUD persistence.
 * Author           : Aditya Salunkhe
 * Input            : BatchEntry entities and String document IDs
 * Output           : Database query and persistence operations on BatchDetails
 * Algorithm        : Inherits standard CRUD operations from MongoRepository.
 * Time Complexity  : O(1) indexed ID lookup; O(n) full collection scan
 * Space Complexity : O(n) for full collection queries
 */

package com.BatchManagementPortal.repository;

import com.BatchManagementPortal.model.BatchEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BatchEntryRepository extends MongoRepository<BatchEntry, String> {
}

