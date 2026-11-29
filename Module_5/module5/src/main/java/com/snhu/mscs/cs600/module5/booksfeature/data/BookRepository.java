
/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 5-2 Activity: Implementing a Framework-Based Web Interface
 * Author: Bourama Mangara
 * Date: October 22, 2026
 * Instructor: Professor Christopher Kardell
 */

package com.snhu.mscs.cs600.module5.booksfeature.data;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {


    /**
     * findByTitle - Find an individual record based on a search
     * term for the title of the book.
     *
     * @param title The title of the book to search for.
     * @return A list of Book objects that match the search term.
     */
    List<Book> findByTitle(String title);
    /**
     * findByAuthor - Find an individual record based on a search
     * term for the author of the book.
     *
     * @param author The author of the book to search for.
     * @return A list of Book objects that match the search term.
     */
    List<Book> findByAuthor(String author);
    /**
     * findByYear - Find an individual record based on a search
     * term for the year of the book.
     *
     * @param year The year of the book to search for.
     * @return A list of Book objects that match the search term.
     */
    List<Book> findByYear(int year);


}
