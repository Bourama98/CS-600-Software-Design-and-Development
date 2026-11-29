/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 6-2 Activity: Feature Implementation and Integration Testing
 * NamePersistenceIntegrationTest.java for testing the Name entity persistence
 * and backfill functionality.
 * Author: Bourama Mangara
 * Date: October 31, 2026
 * Instructor: Professor Christopher Kardell
 */

package com.snhu.mscs.cs600;

import com.snhu.mscs.cs600.namesfeature.data.Name;
import com.snhu.mscs.cs600.namesfeature.data.NameRepository;
import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import com.snhu.mscs.cs600.namesfeature.data.NameService;


@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
@Import(NameService.class)
public class NamePersistenceIntegrationTest {


    @Autowired
    private NameRepository nameRepo;

    @Autowired
    private NameService nameService;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * Simulates an existing database record that
     * has not yet received an email address.
     *
     * Uses SQL only to prepare test data.
     * The application performs the actual backfill.
     */
    private void insertLegacyContact(
            String first, String last) {

        jdbcTemplate.update(
                """
                INSERT INTO names (first, last, email)
                VALUES (?, ?, NULL)
                """,
                first, last
        );

        entityManager.clear();
    }

    private Name findContact(
            String first, String last) {

        return nameRepo.findByLast(last)
                .stream()
                .filter(name ->
                        first.equals(name.getFirst()))
                .findFirst()
                .orElseThrow();
    }

    /**
     * T01: Existing contacts with NULL emails
     * must receive generated email addresses.
     */
    @Test
    void T08_existingRecordsReceiveEmails() {

        insertLegacyContact(
                "LegacyFirst", "LegacyLast"
        );

        int updated =
                nameService.populateMissingEmailsBatch(1000);

        entityManager.flush();
        entityManager.clear();

        Name saved = findContact(
                "LegacyFirst", "LegacyLast"
        );

        assertTrue(updated > 0);

        assertEquals(
                "legacyfirst.legacylast@example.com",
                saved.getEmail()
        );
    }

    /**
     * T02: Generated email addresses must
     * remain saved when records are retrieved.
     */
    @Test
    void T09_generatedEmailPersists() {

        insertLegacyContact(
                "PersistFirst", "PersistLast"
        );

        nameService.populateMissingEmailsBatch(1000);

        entityManager.flush();
        entityManager.clear();

        Name retrieved = findContact(
                "PersistFirst", "PersistLast"
        );

        assertNotNull(retrieved.getEmail());

        assertEquals(
                "persistfirst.persistlast@example.com",
                retrieved.getEmail()
        );
    }

    /**
     * T03: Running the backfill repeatedly
     * must not overwrite existing email values.
     */
    @Test
    void T10_repeatedBackfillPreservesEmails() {

        insertLegacyContact(
                "RepeatFirst", "RepeatLast"
        );

        nameService.populateMissingEmailsBatch(1000);

        entityManager.flush();
        entityManager.clear();

        Name existing = findContact(
                "RepeatFirst", "RepeatLast"
        );

        String originalEmail = existing.getEmail();

        int secondRun =
                nameService.populateMissingEmailsBatch(1000);

        entityManager.flush();
        entityManager.clear();

        Name updated = findContact(
                "RepeatFirst", "RepeatLast"
        );

        assertEquals(originalEmail, updated.getEmail());
        assertEquals(0, secondRun);
    }

    /**
     * T04: New contacts must receive an email
     * automatically through @PrePersist.
     */
    @Test
    void T11_newContactGetsEmail() {

        Name contact = new Name();

        contact.setFirst("John");
        contact.setLast("NewContact");

        nameRepo.saveAndFlush(contact);

        assertNotNull(contact.getId());

        entityManager.clear();

        Name saved = findContact(
                "John", "NewContact"
        );

        assertEquals(
                "john.newcontact@example.com",
                saved.getEmail()
        );
    }

    /**
     * T05: A missing first name must be rejected.
     */
    @Test
    void T12_missingFirstNameRejected() {

        Name contact = new Name();
        contact.setLast("Smith");
        InvalidDataAccessApiUsageException exception = assertThrows(
                InvalidDataAccessApiUsageException.class,
                () -> nameRepo.saveAndFlush(contact)
        );
        assertInstanceOf(IllegalArgumentException.class, exception.getCause());
    }

    /**
     * T06: A missing last name must be rejected.
     */
    @Test
    void T13_missingLastNameRejected() {

        Name contact = new Name();
        contact.setFirst("John");
        InvalidDataAccessApiUsageException exception = assertThrows(
                InvalidDataAccessApiUsageException.class,
                () -> nameRepo.saveAndFlush(contact)
        );
        assertInstanceOf(IllegalArgumentException.class, exception.getCause());
    }

    /**
     * T07: Searching by last name must return
     * the correct matching contact.
     */
    @Test
    void T14_findContactByLastName() {

        Name contact = new Name();

        contact.setFirst("Sarah");
        contact.setLast("SearchTest");

        nameRepo.saveAndFlush(contact);

        List<Name> results =
                nameRepo.findByLast("SearchTest");

        assertTrue(
                results.stream().anyMatch(
                        name -> "Sarah".equals(
                                name.getFirst()
                        )
                )
        );
    }
}

