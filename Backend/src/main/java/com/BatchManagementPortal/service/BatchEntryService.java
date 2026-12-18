/*
 * File Name        : BatchEntryService.java
 * Description      : Business logic service layer for managing BatchEntry records.
 * Author           : Aditya Salunkhe
 * Input            : BatchEntry objects and batch IDs from controller layer
 * Output           : Created, retrieved, updated, or deleted BatchEntry records
 * Algorithm        : Delegates persistence operations to BatchEntryRepository with null/existence checks.
 * Time Complexity  : O(1) for single-record operations; O(n) for getAll
 * Space Complexity : O(n) when returning all batch entries
 */

package com.BatchManagementPortal.service;

import com.BatchManagementPortal.model.BatchEntry;
import com.BatchManagementPortal.repository.BatchEntryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BatchEntryService {

    private final BatchEntryRepository batchEntryRepository;

    public BatchEntryService(BatchEntryRepository batchEntryRepository) {
        this.batchEntryRepository = batchEntryRepository;
    }

    public BatchEntry saveEntry(BatchEntry batchEntry) {
        return batchEntryRepository.save(batchEntry);
    }

    public List<BatchEntry> getAll() {
        return batchEntryRepository.findAll();
    }

    public Optional<BatchEntry> getById(String id) {
        return batchEntryRepository.findById(id);
    }

    public Optional<BatchEntry> updateById(String id, BatchEntry updatedEntry) {
        Optional<BatchEntry> existingOptional = batchEntryRepository.findById(id);
        if (existingOptional.isEmpty()) {
            return Optional.empty();
        }

        BatchEntry existing = existingOptional.get();
        if (updatedEntry.getName() != null && !updatedEntry.getName().isBlank()) {
            existing.setName(updatedEntry.getName().trim());
        }
        if (updatedEntry.getFees() != null && updatedEntry.getFees() >= 0) {
            existing.setFees(updatedEntry.getFees());
        }

        return Optional.of(batchEntryRepository.save(existing));
    }

    public boolean deleteById(String id) {
        if (!batchEntryRepository.existsById(id)) {
            return false;
        }
        batchEntryRepository.deleteById(id);
        return true;
    }
}
