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
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * APIController - 
 * 
 * Purpose:
 *      The purpose of this class is to provide the necessary controller
 *      mappings for a RESTful API. These will utilize additional classes
 *      and libraries as necessary to create and maintain the necessary
 *      API functionality for the Module2 Application.
 * 
 * Class Level Annotations:
 *      @RestController - This tells the spring framework that this
 *      class is providing RESTful API endpoints for the application
 *      and enables those components in the framework.
 * 
 *      @RequestMapping - This tells the spring framework what the 
 *      root of the namespace is for our RESTful API.
 * 
 * Sample Output:
 *      Accessing the 'version' endpoint provided by this application
 *      through the URL http://127.0.0.1:8080/api/v1/version should
 *      result in:
 *              Version-1.0
 * 
 * Constraints: N/A
 * 
 * Expected Results:
 *      Each API endpoint in this class should respond as defined and
 *      documented to appropriely formatted calls.
 * 
 * Version              Author      Date            Description
 * ***********************************************************************
 *     1                 fjm        29-Sep-2025     Initial Creation
 */
@RestController
@RequestMapping("/api/v1")
public class APIController implements TestData {

    @Autowired
    private BookService bookService;

    /**
     * APIController - This is a generic placeholder for the 
     * constructor for this class. Its purpose is to provide a placeholder
     * as future development on this application may require adaptations
     * to the constructor.
     */
    public APIController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * getVersion - This method supports a simple return of what version
     * of the API is being provided. This should be changed when major
     * changes are made to this API.
     * 
     * Annotations:
     *      @GetMapping - This annotation indicates the name of the 
     *      endpoint. It is added to the end of the value of 
     *      @RequestMapping that sets the namespace for this class.
     * 
     * @return String indicating the version of the API being provided.
     */
    @GetMapping("/version")
    public String getVersion(){
        return "Version-1.0";
    }

    /**
     * getBooks - This method supports the display of a list of books.
     * As currently constructed this pulls the data from the static 
     * book list in the TestData interface.
     * 
     * Annotations:
     *      @GetMapping - This annotation indicates the name of the 
     *      endpoint. It is added to the end of the value of 
     *      @RequestMapping that sets the namespace for this class.
     *
     * @return Legacy JSON-formatted string containing book information.
     */
//    @GetMapping("/books")
//    public String getBooks(){
//        String out = new String();
//
//        // Setup for JSON
//        out = out + "{ [ ";
//        for (String i: book_list)
//        {
//            out = out + "\"" + i + "\"";
//            if(!i.equals(book_list[(book_list.length - 1)]))
//            {
//                out = out + ",";
//            }
//        }
//        out = out + " ] }";
//        return out;
//    }


/**
     * getBooks - This method supports the display of a list of books.
     * This version of the /books endpoint calls for the data directly from the
     * Postgres Database.
     *
     * Annotations:
     *      @GetMapping - This annotation indicates the name of the
     *      endpoint. It is added to the end of the value of
     * @return A JSON structure (as a String) containing the list of
     *         books, book authors, and date of first publication.
     */
    @GetMapping("/book")
    public List<Book> getBooks() {
        return bookService.findAllBooks();
    }

    /**
     * getBookByTitle - This method supports the display of one or more books
     * that match the title provided as a RESTful parameter from Postgres Database.
     *
     * Annotations:
     *      @GetMapping - This annotation indicates the name of the
     *      endpoint. It is added to the end of the value of
     *      @RequestMapping that sets the namespace for this class.
     *
     * @return A JSON structure (as a String) containing the list of
     *         books, book authors, and date of first publication for a given title.
     */
    @GetMapping("/book/{title}")
    public List<Book> getBookByTitle(@PathVariable String title) {
        return bookService.findByTitle(title);
    }

    /**
     * getBookByAuthor - This method supports the display of one or more books
     * that match the author provided as a RESTful parameter from Postgres Database.
     *
     * Annotations:
     *      @GetMapping - This annotation indicates the name of the
     *      endpoint. It is added to the end of the value of
     *      @RequestMapping that sets the namespace for this class.
     *
     * @return A JSON structure (as a String) containing the list of
     *         books, book authors, and date of first publication for a given author.
     */
    @GetMapping("/book/author/{author}")
    public List<Book> getBookByAuthor(@PathVariable String author) {
        return bookService.findByAuthor(author);
    }
    /**
     * getBookByYear - This method supports the display of one or more books
     * that match the year provided as a RESTful parameter from Postgres Database.
     *
     * Annotations:
     *      @GetMapping - This annotation indicates the name of the
     *      endpoint. It is added to the end of the value of
     *      @RequestMapping that sets the namespace for this class.
     *
     * @return A JSON structure (as a String) containing the list of
     *         books, book authors, and date of first publication for a given year.
     */
    @GetMapping("/book/year/{year}")
    public List<Book> getBookByYear(@PathVariable int year) {
        return bookService.findByYear(year);
    }

    /**
     * insertBook - This method supports the insertion of a new book
     * into the Postgres Database.
     *
     * Annotations:
     *      @PostMapping - This annotation indicates the name of the
     *      endpoint. It is added to the end of the value of
     *      @RequestMapping that sets the namespace for this class.
     *
     * @return The Book object that was inserted into the database.
     */
    @PostMapping ("/book")
    public Book insertBook(@RequestParam String title, @RequestParam String author, @RequestParam int year) {
        return bookService.insertBook(title, author, year);
    }
}
