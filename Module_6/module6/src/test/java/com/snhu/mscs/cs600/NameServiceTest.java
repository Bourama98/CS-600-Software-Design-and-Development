/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 6-2 Activity: Feature Implementation and Integration Testing
 * NameServiceTest.java for testing the NameService class.
 * Author: Bourama Mangara
 * Date: October 31, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600;

import com.snhu.mscs.cs600.namesfeature.data.Name;
import com.snhu.mscs.cs600.namesfeature.data.NameRepository;
import com.snhu.mscs.cs600.namesfeature.data.NameService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NameServiceTest {

    /**
     * Mocked NameRepository to simulate database interactions.
     */
    @Mock
    private NameRepository nameRepository;

    /**
     * NameService instance with injected mocked dependencies.
     */
    @InjectMocks
    private NameService nameService;

    /**
     * A sample Name object used in tests.
     */
    private Name contact;

    /**
     * Setup method to initialize a sample Name object before each test.
     */
    @BeforeEach
    void setup(){
        contact = new Name();
        contact.setFirst("John");
        contact.setLast("Doe");
    }
    /**
     * Test to verify that the NameService generates an email when it is missing.
     */
    @Test
    void T01_generatesEmailWhenMissing(){
        when(nameRepository.findByEmailIsNullOrderByIdAsc(PageRequest.of(0, 10))).thenReturn(List.of(contact));
        int updatedCount = nameService.populateMissingEmailsBatch(10);
        assertEquals(1, updatedCount);
        assertEquals("john.doe@example.com", contact.getEmail());
    }
    /**
     * Test to verify that the NameService does not modify existing emails.
     */
    @Test
    void T02_doesNotModifyExistingEmails() {

        // An existing email does not match EmailIsNull.
        contact.setEmail("existing@example.com");

        when(nameRepository.findByEmailIsNullOrderByIdAsc(
                PageRequest.of(0, 10)))
                .thenReturn(List.of());

        int updatedCount =
                nameService.populateMissingEmailsBatch(10);

        assertEquals(0, updatedCount);
        assertEquals(
                "existing@example.com",
                contact.getEmail()
        );
    }

    /**
     * Test to verify that the NameService skips contacts with missing names.
     */
    @Test
    void T03_skipsContactsWithMissingNames() {

        contact.setFirst("");

        when(nameRepository.findByEmailIsNullOrderByIdAsc(
                PageRequest.of(0, 10)))
                .thenReturn(List.of(contact));

        int updatedCount =
                nameService.populateMissingEmailsBatch(10);

        assertEquals(0, updatedCount);
        assertNull(contact.getEmail());
    }

    /**
     * Test to verify that the NameService rejects an invalid batch size.
     */
    @Test
    void T04_rejectsInvalidBatchSize() {

        assertThrows(
                IllegalArgumentException.class,
                () -> nameService.populateMissingEmailsBatch(0)
        );

        verifyNoInteractions(nameRepository);
    }

    /**
     * Test to verify that the NameService limits records using PageRequest.
     */
    @Test
    void T05_limitsRecordsUsingPageRequest() {

        when(nameRepository.findByEmailIsNullOrderByIdAsc(
                PageRequest.of(0, 5)))
                .thenReturn(List.of(contact));

        nameService.populateMissingEmailsBatch(5);

        verify(nameRepository).findByEmailIsNullOrderByIdAsc(
                PageRequest.of(0, 5)
        );
    }
}
