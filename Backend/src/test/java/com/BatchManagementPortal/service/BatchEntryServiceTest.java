/*
 * File Name        : BatchEntryServiceTest.java
 * Description      : Unit tests for BatchEntryService CRUD and partial-update logic.
 * Author           : Aditya Salunkhe
 * Input            : BatchEntry instances and IDs mocked through BatchEntryRepository
 * Output           : Verified service return values and repository interactions
 * Algorithm        : Uses Mockito mocks for BatchEntryRepository to validate service behavior in isolation.
 * Time Complexity  : O(1) per test case
 * Space Complexity : O(1)
 */

package com.BatchManagementPortal.service;

import com.BatchManagementPortal.model.BatchEntry;
import com.BatchManagementPortal.repository.BatchEntryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BatchEntryServiceTest {

    @Mock
    private BatchEntryRepository batchEntryRepository;

    @InjectMocks
    private BatchEntryService batchEntryService;

    @Test
    void saveEntryPersistsBatch() {
        BatchEntry entry = new BatchEntry(null, "PPA", 30000);
        BatchEntry saved = new BatchEntry("675a10000000000000000001", "PPA", 30000);
        when(batchEntryRepository.save(entry)).thenReturn(saved);

        BatchEntry result = batchEntryService.saveEntry(entry);
        assertEquals("675a10000000000000000001", result.getId());
        assertEquals("PPA", result.getName());
        assertEquals(30000, result.getFees());
    }

    @Test
    void getAllReturnsAllBatches() {
        when(batchEntryRepository.findAll()).thenReturn(List.of(
                new BatchEntry("1", "PPA", 30000),
                new BatchEntry("2", "LB", 32000)
        ));

        List<BatchEntry> results = batchEntryService.getAll();
        assertEquals(2, results.size());
    }

    @Test
    void updateByIdUpdatesNonBlankFields() {
        BatchEntry existing = new BatchEntry("1", "PPA", 30000);
        BatchEntry patch = new BatchEntry(null, "  PPA Advanced  ", 35000);
        when(batchEntryRepository.findById("1")).thenReturn(Optional.of(existing));
        when(batchEntryRepository.save(any(BatchEntry.class))).thenAnswer(inv -> inv.getArgument(0));

        Optional<BatchEntry> updated = batchEntryService.updateById("1", patch);
        assertTrue(updated.isPresent());
        assertEquals("PPA Advanced", updated.get().getName());
        assertEquals(35000, updated.get().getFees());
    }

    @Test
    void deleteByIdReturnsFalseWhenMissing() {
        when(batchEntryRepository.existsById("missing")).thenReturn(false);

        assertFalse(batchEntryService.deleteById("missing"));
        verify(batchEntryRepository, never()).deleteById(anyString());
    }

    @Test
    void deleteByIdDeletesWhenPresent() {
        when(batchEntryRepository.existsById("1")).thenReturn(true);

        assertTrue(batchEntryService.deleteById("1"));
        verify(batchEntryRepository).deleteById("1");
    }
}

