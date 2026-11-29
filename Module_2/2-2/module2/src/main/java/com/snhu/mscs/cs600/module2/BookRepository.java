
/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * Module 2-2 Activity: PostgreSQL Integration Using Spring Data JPA
 * Author: Bourama Mangara
 * Date: October 4, 2026
 * Instructor: Professor Christopher Kardell
 */

package com.snhu.mscs.cs600.module2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {


    /**
     * findByTitle - Find an individual record based on a search
     * term for the title of the book.
     *
     * @param title The title of the book to search for.
     * @return A list of Book objects that match the search term.
     */
    @Query(nativeQuery = true, value = "SELECT id, title, author, year FROM books WHERE title = :searchTerm")
    List<Book> findByTitle(@Param("searchTerm") String title);
    /**
     * findByAuthor - Find an individual record based on a search
     * term for the author of the book.
     *
     * @param author The author of the book to search for.
     * @return A list of Book objects that match the search term.
     */
    @Query(nativeQuery = true, value = "SELECT id, title, author, year FROM books WHERE author = :searchTerm")
    List<Book> findByAuthor(@Param("searchTerm") String author);
    /**
     * findByYear - Find an individual record based on a search
     * term for the year of the book.
     *
     * @param year The year of the book to search for.
     * @return A list of Book objects that match the search term.
     */
    @Query(nativeQuery = true, value = "SELECT id, title, author, year FROM books WHERE year = :searchTerm")
    List<Book> findByYear(@Param("searchTerm") int year);

    /**
     * findAllBooks - Retrieve all book records from the database.
     *
     * @return A list of all Book objects.
     */
    @Query(nativeQuery = true, value = "SELECT id, title, author, year FROM books")
    List<Book> findAllBooks();


}
