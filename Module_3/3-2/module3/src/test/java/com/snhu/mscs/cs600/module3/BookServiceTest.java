/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * Module 3-2 Activity: Integrating Security Frameworks in Software Testing
 * Author: Bourama Mangara
 * Date: October 10, 2026
 * Instructor: Professor Christopher Kardell
 */

package com.snhu.mscs.cs600.module3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class BookServiceTest {
    /**
     * Mocked instance of BookRepository to simulate database interactions.
     */
    @Mock
    private BookRepository bookRepository;

    private BookService bookService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        bookService = new BookService(bookRepository);
    }
    /**
     * Test for the findAllBooks method in BookService.
     * This test verifies that the service correctly retrieves all books from the repository.
     */
    @Test
    void testFindAllBooks() {
        // Implement test logic for findAllBooks method
        List<Book> books = List.of(
                new Book(1L, "Book 1", "Author 1", 2020),
                new Book(2L, "Book 2", "Author 2", 2021)
        );

        when(bookRepository.findAll()).thenReturn(books);
        List<Book> result = bookService.findAllBooks();
        // Add assertions to verify the result
        assertEquals(2, result.size());
        verify(bookRepository).findAll();
    }
   /**
     * Test for the findByTitle method in BookService.
     * This test verifies that the service correctly retrieves books by a specific title.
     */
    @Test
    void testFindByTitle() {
        // Implement test logic for findByTitle method
        String title = "Book 1";
        List<Book> books = List.of(new Book(1L, title, "Author 1", 2020));

        when(bookRepository.findByTitle(title)).thenReturn(books);
        List<Book> result = bookService.findByTitle(title);
        // Add assertions to verify the result
        assertEquals(1, result.size());
        assertEquals(title, result.get(0).getTitle());
        verify(bookRepository).findByTitle(title);
    }
    /**
     * Test for the findByAuthor method in BookService.
     * This test verifies that the service correctly retrieves books by a specific author.
     */
    @Test
    void testFindByAuthor() {
        Book book = new Book(2L, "Spring Boot", "Test Author", 2020);
        when(bookRepository.findByAuthor("Test Author")).thenReturn(List.of(book));
        List<Book> result = bookService.findByAuthor("Test Author");
        // Add assertions to verify the result
        assertEquals(1, result.size());
        assertEquals("Test Author", result.get(0).getAuthor());
        verify(bookRepository).findByAuthor("Test Author");
    }
    /**
     * Test for the findByYear method in BookService.
     * This test verifies that the service correctly retrieves books published in a specific year.
     */
    @Test
    void testFindByYear() {
        Book book = new Book(3L, "Software Design", "Test Author2", 2018);
        when(bookRepository.findByYear(2018)).thenReturn(List.of(book));
        List<Book> result = bookService.findByYear(2018);
        // Add assertions to verify the result
        assertEquals(1, result.size());
        assertEquals(2018, result.get(0).getYear());
        verify(bookRepository).findByYear(2018);
    }
    /**
     * Test for the insertBook method in BookService.
     * This test uses a mocked repository to verify that the service sends
     * the correct book information to save() and returns the saved book.
     * It does not insert data into the actual database.
     */
    @Test
    void testInsertBook() {

        Book savedBook = new Book(
                101L, "New Book", "Test Author", 2026
        );

        // Return the saved book when the repository is called.
        when(bookRepository.save(any(Book.class)))
                .thenReturn(savedBook);

        // Call the service method.
        Book result = bookService.insertBook(
                "New Book", "Test Author", 2026
        );

        // Verify the returned book.
        assertNotNull(result);
        assertEquals(101L, result.getId());
        assertEquals("New Book", result.getTitle());

        // Verify that the repository received the correct book.
        verify(bookRepository).save(argThat(book ->
                book.getId() == null &&
                        book.getTitle().equals("New Book") &&
                        book.getAuthor().equals("Test Author") &&
                        book.getYear() == 2026
        ));
    }
    /**
     * Tests that a blank title is rejected when inserting a book,
     * and that the repository's save method is never called.
     */
    @Test
    void testInsertBookBlankTitle() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> bookService.insertBook(" ", "Jane Austen", 1813)
        );

        assertEquals("Book title is required",
                exception.getMessage());

        verify(bookRepository, never()).save(any(Book.class));
    }

    /**
     * Tests that a blank author is rejected when inserting a book,
     * and that the repository's save method is never called.
     */
    @Test
    void testInsertBookBlankAuthor() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> bookService.insertBook(
                        "Pride and Prejudice", "", 1813)
        );

        assertEquals("Book author is required",
                exception.getMessage());

        verify(bookRepository, never()).save(any(Book.class));
    }

    /**
     * Tests that an invalid year is rejected when inserting a book,
     * and that the repository's save method is never called.
     */
    @Test
    void testInsertBookZeroYear() {

        assertThrows(IllegalArgumentException.class, () ->
                bookService.insertBook("Pride and Prejudice", "Jane Austen", 0));

        verify(bookRepository, never()).save(any(Book.class));
    }
    /**
     * Tests that a negative year is rejected when inserting a book,
     * and that the repository's save method is never called.
     */
    @Test
    void testInsertBookNegativeYear() {

        assertThrows(IllegalArgumentException.class, () ->
                bookService.insertBook("Pride and Prejudice", "Jane Austen", -1813));

        verify(bookRepository, never()).save(any(Book.class));
    }
    /**
     * Tests that a year with less than four digits is rejected when inserting a book,
     * and that the repository's save method is never called.
     */
    @Test
    void testInsertBookYearDigitsLessThanFour() {

        assertThrows(IllegalArgumentException.class, () ->
                bookService.insertBook("Pride and Prejudice", "Jane Austen", 813));

        verify(bookRepository, never()).save(any(Book.class));
    }
}
