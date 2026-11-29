/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * Module 2-2 Activity: PostgreSQL Integration Using Spring Data JPA
 * Author: Bourama Mangara
 * Date: October 4, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.module2;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    /**
     * BookRepository - This is the repository interface that provides
     * the necessary functionality to interact with the Postgres Database.
     */
    @Autowired
    private BookRepository bookRepository;

    /**
     * Constructor for the BookService class that initializes the BookRepository.
     *
     * @param bookRepository The repository interface for interacting with the database.
     */
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * findAllBooks - Retrieve all book records from the database.
     *
     * @return A list of all Book objects.
     */
    public List<Book> findAllBooks() {

        return bookRepository.findAllBooks();
    }

    /**
     * findByTitle - Find book records based on the title.
     *
     * @param title The title of the book to search for.
     * @return A list of Book objects that match the title.
     */
    public List<Book> findByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    /**
     * findByAuthor - Find book records based on the author.
     *
     * @param author The author of the book to search for.
     * @return A list of Book objects that match the author.
     */
    public List<Book> findByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    /**
     * findByYear - Find book records based on the year.
     *
     * @param year The year of the book to search for.
     * @return A list of Book objects that match the year.
     */
    public List<Book> findByYear(int year) {
        return bookRepository.findByYear(year);
    }

    /**
     * insertBook - Insert a new book record into the database.
     *
     * @param title  The title of the book.
     * @param author The author of the book.
     * @param year   The year the book was published.
     * @return The inserted Book object.
     */
    public Book insertBook(String title, String author, int year) {
        Book book = new Book(null, title, author, year);
        return bookRepository.save(book);
    }
}
