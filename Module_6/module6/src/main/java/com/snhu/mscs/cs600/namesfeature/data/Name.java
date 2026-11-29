/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 6-2 Activity: Feature Implementation and Integration Testing
 * Author: Bourama Mangara
 * Date: October 31, 2026
 * Instructor: Professor Christopher Kardell
 */

package com.snhu.mscs.cs600.namesfeature.data;

/**
 * Imports to support the record that will be obtained from the Database. 
 */
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.Locale;

/**
 * Name - 
 * 
 * Purpose:
 *      The purpose of this class is to provide the representation of a single
 *      record as it exists in the database. This is considered an 'Entity'
 *      class because it defines the object that represents the database record.
 *      Complex applications may have more than one Entity class for interacting
 *      with the database through the Spring Data JPA framework.
 *
 * Class Level Annotations:
 *      @Entity - This tells the Spring framework that this class defines an
 *      object that will be used to represent a record from the database 
 *      connected through Spring Data JPA.
 * 
 * Sample Output: N/A
 * 
 * Constraints: N/A
 * 
 * Expected Results: 
 *      This class will be used to represent data from and persist data to the
 *      database connected through the Spring Data JPA framework.
 * 
 * Version              Author      Date            Description
 * ***********************************************************************
 *     1                 fjm        29-Sep-2025     Initial Creation
 */
@Entity
@Table(name = "names")
public class Name {

    /**
     * id - The unique id (and Primary key) for the data record.
     * 
     * Annotations:
     *      @Id - indicates to the framework that this variable represents the
     *      primary key used by the data record.
     *      @GeneratedValue - indicates to the framework that when a new object
     *      is created by the application, the framework will assign it a unique
     *      value. The strategy selected here (GenerationType.SEQUENCE) uses 
     *      the sequence object that has already been created in the database
     *      to obtain the next value.
     */
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "names_id_generator"
    )
    @SequenceGenerator(
            name = "names_id_generator",
            sequenceName = "names_id_seq",
            allocationSize = 1
    )
    // The @JdbcTypeCode annotation is used to specify the JDBC type code for the id field. In this case, it is set to Types.INTEGER, indicating that the id field should be treated as an integer in the database.
    @JdbcTypeCode(Types.INTEGER)
    private Long id;

    /**
     * first - The first name of the individual in the record.
     */
    private String first;

    /**
     * middle - The middle name of the individual in the record.
     */
    private String middle;

    /**
     * last - The last name of the individual in the record.
     */
    private String last;

    /**
     * suffix - A possible suffix for the name in the record.
     */
    private String suffix;

    /**
     * Author: Bourama Mangara
     * email - The email address of the individual in the record.
     */
    @Column(name = "email", length = 128)
    private String email;

    /**
     * The following section includes the default (empty) constructor as well as
     * accessor and mutator methods to provide encapsulation for each of the four 
     * data attributes. Comments have not been provided as these are trivial.
     */

    public Name() {
        // Default constructor
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long val)
    {
        id = val;
    }

    public String getFirst()
    {
        return new String(first);
    }
    
    public void setFirst(String newFirst)
    {
        first = new String(newFirst);
    }

    public String getMiddle()
    {
        return new String(middle);
    }

    public void setMiddle(String newMiddle)
    {
        middle = new String(newMiddle);
    }
    
    public String getLast()
    {
        return last;
    }

    public void setLast(String newLast)
    {
        last = new String(newLast);
    }

    public String getSuffix()
    {
        return suffix;
    }

    public void setSuffix(String newSuffix)
    {
        suffix = new String(newSuffix);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @PrePersist
    public void generateEmail()
    {
        if(first == null || first.isBlank() || last == null || last.isBlank()){
            throw new IllegalArgumentException("First and Last names must be provided to generate email.");
        }
        email = first.trim().toLowerCase(Locale.ROOT) + "." + last.trim().toLowerCase(Locale.ROOT) +"@example.com";
    }

}
