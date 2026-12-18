/*
 * File Name        : BatchEntry.java
 * Description      : MongoDB document model representing a training batch and its fee details.
 * Author           : Aditya Salunkhe
 * Input            : Batch name and fee amount
 * Output           : Persisted document mapped to the BatchDetails MongoDB collection
 * Algorithm        : POJO entity mapped via Spring Data MongoDB annotations and Lombok accessors.
 * Time Complexity  : O(1) field access
 * Space Complexity : O(1) per document instance
 */

package com.BatchManagementPortal.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "BatchDetails")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BatchEntry {

    @Id
    private String id;
    private String name;
    private Integer fees;
}
