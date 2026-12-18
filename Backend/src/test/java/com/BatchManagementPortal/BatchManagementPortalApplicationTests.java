/*
 * File Name        : BatchManagementPortalApplicationTests.java
 * Description      : Integration smoke test verifying the Spring Boot application context loads.
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : Test pass if Spring context and MongoDB configuration initialize cleanly
 * Algorithm        : Boots the Spring Boot test context using @SpringBootTest.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

package com.BatchManagementPortal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BatchManagementPortalApplicationTests {

    @Test
    void contextLoads() {
    }
}

