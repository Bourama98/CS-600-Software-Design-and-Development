/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 6-2 Activity: Feature Implementation and Integration Testing
 * EmailBackfillJobTest.java for testing the EmailBackfillJob class.
 * Author: Bourama Mangara
 * Date: October 31, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600;

import com.snhu.mscs.cs600.namesfeature.data.EmailBackfillJob;
import com.snhu.mscs.cs600.namesfeature.data.NameService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class EmailBackfillJobTest {
    private NameService nameService;
    private EmailBackfillJob emailBackfillJob;
    /**
     * Setup method to initialize the EmailBackfillJob and mock NameService before each test.
     */
    @BeforeEach
    void setup() {
        nameService = mock(NameService.class);
        emailBackfillJob = new EmailBackfillJob(nameService);
        ReflectionTestUtils.setField(emailBackfillJob, "batchSize", 10);
    }
    /**
     * Test to verify that the EmailBackfillJob calls the NameService with the configured batch size.
     */
    @Test
    void T06_callsServiceWithConfiguredBatchSize() {
        when(nameService.populateMissingEmailsBatch(10)).thenReturn(10);
        emailBackfillJob.backfillMissingEmails();
        verify(nameService, times(1)).populateMissingEmailsBatch(10);
    }
    /**
     * Test to verify that the EmailBackfillJob handles the case when there are no missing emails.
     */
    @Test
    void T07_doesNotFailWhenThereAreNoMissingEmails() {
        when(nameService.populateMissingEmailsBatch(10)).thenReturn(0);
        assertDoesNotThrow(() -> emailBackfillJob.backfillMissingEmails());

        verify(nameService, times(1)).populateMissingEmailsBatch(10);

    }

}
