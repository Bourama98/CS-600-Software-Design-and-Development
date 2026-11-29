/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 5-2 Activity: Implementing a Framework-Based Web Interface
 * Author: Bourama Mangara
 * Date: October 22, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.module5.base.ui;

/**
 * Imports that support the Vaadin flow UI.
 */
import com.snhu.mscs.cs600.module5.base.ui.component.ViewToolbar;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

/**
 * The toolbar we have created for this application
 */
/**
 * Annotation that allows this view to be used without being authenticated.
 */



/**
 * AboutView - 
 * 
 * Purpose:
 *      The purpose of this class is to provide the UI view for a simple
 *      page that describes the purpose of this application. This is a very
 *      basic implementation of a view that has a single component 
 *      (an HTML Div object) styled to contain HTML formatted text.
 * 
 * Extends: 
 *      VeritcalLayout - A basic layout structure where items are added to
 *      the canvas in a vertical orientation.
 *
 * Class Level Annotations:
 *      @Route - This tells the Vaadin framework what the URL path is 
 *      relative to our base URL. "" is the default route for the 
 *      application.
 *      @AnonymousAllowed - This tells Vaadin and Spring Security that 
 *      this page can be displayed without the user having logged in.
 *      @Menu - This indicates to the Vaadin framework that the view 
 *      should be represented in any menu component for the application
 *      and provides the parameters to order, display, and name the 
 *      menu item.
 * 
 * Sample Output: N/A
 * 
 * Constraints: N/A
 * 
 * Expected Results: 
 *      This class will be used as a landing page for the UI.
 * 
 * Version              Author      Date            Description
 * ***********************************************************************
 *     1                 fjm        20-Oct-2025     Initial Creation
 */
@Route("")
@AnonymousAllowed
@Menu(order = 0, icon = "vaadin:clipboard-check", title = "About")
public class AboutView extends VerticalLayout {

    /**
     * AboutView - As this is a very simple page for our application to display
     *             as a default, all of the configuration is handled in the 
     *             default constructor.
     */
    public AboutView() {

        StringBuilder text = new StringBuilder();

        text.append("<h3>📖 Welcome to Module5 Book Management</h3>");

        text.append("<p>Module5 is a web-based book management application " +
                "developed for the CS-600 Software Design and Development " +
                "course at Southern New Hampshire University.</p>");

        text.append("<h3>📚 Application Features</h3>");
        text.append("<p>✔ View books by title, author, and year.<br>");
        text.append("✔ Add new books and update existing records.<br>");
        text.append("✔ Allow users to delete book records.<br>");
        text.append("✔ Role based access control not implemented.<br>");
        text.append("✔ Secure user login and role-based access control.</p>");

        text.append("<h3>⚙ Technologies Used</h3>");
        text.append("<p>Java, Spring Boot, Vaadin, Spring Security, " +
                "Spring Data JPA, and PostgreSQL.</p>");

        text.append("<h3>🎯 Project Purpose</h3>");
        text.append("<p>This project demonstrates how a Vaadin user interface " +
                "connects to Spring Boot services and a PostgreSQL database " +
                "to perform CRUD operations securely.</p>");

        text.append("<p><small>Developed by Bourama Mangara | " +
                "SNHU | CS-600</small></p>");
        // Create a Div to hold the content and apply styling
        Div content = new Div();
        content.getStyle()
                .set("display", "block")
                .set("line-height", "1.6");

        content.getElement().setProperty("innerHTML", text.toString());

        // Keep the drawer toggle from the original lab.
        add(new ViewToolbar("About"));
        add(content);
    }
}

