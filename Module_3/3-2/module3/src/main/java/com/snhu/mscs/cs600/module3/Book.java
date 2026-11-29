/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * Module 3-2 Activity: Integrating Security Frameworks in Software Testing
 * Author: Bourama Mangara
 * Date: October 10, 2026
 * Instructor: Professor Christopher Kardell
 */
/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * Module 3-2 Activity: Integrating Security Frameworks in Software Testing
 * Author: Bourama Mangara
 * Date: October 10, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.module3;

import jakarta.persistence.*;


@Entity
@Table(name = "books")
public class Book {
/**
 * id - The unique id (and Primary key) for the data record.
 * */
@Id
@GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "books_id_generator"
)
@SequenceGenerator(
        name = "books_id_generator",
        sequenceName = "books_id_seq",
        allocationSize = 1
)
private Long id;

/**
 * title - The title of the book in the record.
 * */
private String title;

/**
 * author - The author of the book in the record.
 * */
private String author;

/**
 * year - The year the book was published.
 * */
private int year;

/**
 * Default Constructor empty constructor for the Book class.
 */
public Book() {
}

/**
 * Constructor for the Book class that initializes all attributes.
 *
 * @param id     The unique id (and Primary key) for the data record.
 * @param title  The title of the book in the record.
 * @param author The author of the book in the record.
 * @param year   The year the book was published.
 */
public Book(Long id, String title, String author, int year) {
    this.id = id;
    this.title = title;
    this.author = author;
    this.year = year;
}

/**
 * The following section includes accessor
 * and mutator methods to provide encapsulation
 * for each of the four data attributes.
 */
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public String getAuthor() {
    return author;
}

public void setAuthor(String author) {
    this.author = author;
}

public int getYear() {
    return year;
}

public void setYear(int year) {
    this.year = year;
}


}
