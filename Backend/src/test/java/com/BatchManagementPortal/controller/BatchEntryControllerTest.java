/*
 * File Name        : BatchEntryControllerTest.java
 * Description      : Unit tests for BatchEntryController and HealthCheck REST endpoints.
 * Author           : Aditya Salunkhe
 * Input            : Simulated HTTP requests via MockMvc against mocked BatchEntryService
 * Output           : Verified HTTP status codes and JSON/text payloads
 * Algorithm        : Uses Mockito mocks with MockMvc standalone setup to test controller routing and validation.
 * Time Complexity  : O(1) per test case
 * Space Complexity : O(1)
 */

package com.BatchManagementPortal.controller;

import com.BatchManagementPortal.model.BatchEntry;
import com.BatchManagementPortal.service.BatchEntryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class BatchEntryControllerTest {

    @Mock
    private BatchEntryService batchEntryService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(
                new BatchEntryController(batchEntryService),
                new HealthCheck()
        ).build();
    }

    @Test
    void healthCheckReturnsLiveMessage() throws Exception {
        mockMvc.perform(get("/check"))
                .andExpect(status().isOk())
                .andExpect(content().string("Batch Management Portal is Live"));
    }

    @Test
    void getAllBatchesReturnsList() throws Exception {
        BatchEntry sample = new BatchEntry("675a10000000000000000001", "PPA", 30000);
        when(batchEntryService.getAll()).thenReturn(List.of(sample));

        mockMvc.perform(get("/batches"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("675a10000000000000000001"))
                .andExpect(jsonPath("$[0].name").value("PPA"))
                .andExpect(jsonPath("$[0].fees").value(30000));
    }

    @Test
    void getBatchByIdReturnsNotFoundWhenMissing() throws Exception {
        when(batchEntryService.getById("missing-id")).thenReturn(Optional.empty());

        mockMvc.perform(get("/batches/id/missing-id"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createBatchReturnsCreated() throws Exception {
        BatchEntry saved = new BatchEntry("675a10000000000000000002", "Python", 28000);
        when(batchEntryService.saveEntry(any(BatchEntry.class))).thenReturn(saved);

        mockMvc.perform(post("/batches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Python\",\"fees\":28000}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("675a10000000000000000002"))
                .andExpect(jsonPath("$.name").value("Python"))
                .andExpect(jsonPath("$.fees").value(28000));
    }

    @Test
    void createBatchRejectsBlankName() throws Exception {
        mockMvc.perform(post("/batches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"   \",\"fees\":28000}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateBatchReturnsUpdatedRecord() throws Exception {
        BatchEntry updated = new BatchEntry("675a10000000000000000001", "PPA-Pro", 35000);
        when(batchEntryService.updateById(eq("675a10000000000000000001"), any(BatchEntry.class)))
                .thenReturn(Optional.of(updated));

        mockMvc.perform(put("/batches/id/675a10000000000000000001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"PPA-Pro\",\"fees\":35000}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("PPA-Pro"))
                .andExpect(jsonPath("$.fees").value(35000));
    }

    @Test
    void deleteBatchReturnsNoContentWhenDeleted() throws Exception {
        when(batchEntryService.deleteById("675a10000000000000000001")).thenReturn(true);

        mockMvc.perform(delete("/batches/id/675a10000000000000000001"))
                .andExpect(status().isNoContent());
    }
}

