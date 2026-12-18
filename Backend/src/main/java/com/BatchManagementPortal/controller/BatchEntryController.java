/*
 * File Name        : BatchEntryController.java
 * Description      : REST controller exposing CRUD endpoints under /batches for batch records.
 * Author           : Aditya Salunkhe
 * Input            : HTTP requests with BatchEntry JSON payloads or path variable IDs
 * Output           : ResponseEntity with JSON batch data and standard HTTP status codes
 * Algorithm        : Validates inputs, invokes BatchEntryService, and maps results to REST responses.
 * Time Complexity  : O(1) for ID-based operations; O(n) for listing all batches
 * Space Complexity : O(n) when returning n batch records
 */

package com.BatchManagementPortal.controller;

import com.BatchManagementPortal.model.BatchEntry;
import com.BatchManagementPortal.service.BatchEntryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/batches")
@CrossOrigin(origins = "*")
public class BatchEntryController {

    private final BatchEntryService batchEntryService;

    public BatchEntryController(BatchEntryService batchEntryService) {
        this.batchEntryService = batchEntryService;
    }

    @GetMapping
    public ResponseEntity<List<BatchEntry>> getAll() {
        List<BatchEntry> allData = batchEntryService.getAll();
        return new ResponseEntity<>(allData, HttpStatus.OK);
    }

    @GetMapping("/id/{myid}")
    public ResponseEntity<BatchEntry> getBatchEntryById(@PathVariable String myid) {
        Optional<BatchEntry> batchEntry = batchEntryService.getById(myid);
        return batchEntry
                .map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<BatchEntry> createEntry(@RequestBody BatchEntry myentry) {
        if (myentry == null || myentry.getName() == null || myentry.getName().isBlank()
                || myentry.getFees() == null || myentry.getFees() < 0) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        // Clear client-supplied ID on create so MongoDB assigns a fresh ObjectId.
        myentry.setId(null);
        myentry.setName(myentry.getName().trim());
        BatchEntry saved = batchEntryService.saveEntry(myentry);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/id/{myid}")
    public ResponseEntity<BatchEntry> updateEntryById(@PathVariable String myid, @RequestBody BatchEntry myentry) {
        if (myentry == null || (myentry.getFees() != null && myentry.getFees() < 0)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Optional<BatchEntry> updated = batchEntryService.updateById(myid, myentry);
        return updated
                .map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/id/{myid}")
    public ResponseEntity<Void> deleteEntryById(@PathVariable String myid) {
        boolean deleted = batchEntryService.deleteById(myid);
        if (!deleted) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
