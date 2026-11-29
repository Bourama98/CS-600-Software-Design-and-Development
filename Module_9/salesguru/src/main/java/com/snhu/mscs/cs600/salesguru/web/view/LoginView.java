/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * LoginView.java for modeling the login view of the application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view;

import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.*;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route(value = "login", autoLayout = false)
@PageTitle("Login | Sales Guru+")
@AnonymousAllowed
@Menu(order = 3, icon = "vaadin:clipboard-check", title = "Login")
public class LoginView extends VerticalLayout
        implements BeforeEnterObserver {

    private final LoginForm login = new LoginForm();
   /**
     * Constructor for the LoginView class.
     *
     * Purpose:
     *      The purpose of this constructor is to initialize the LoginView
     *      class and configure the layout and components for the login
     *      page of the application.
     *
     * Parameters: None
     *
     * Returns: None
     */
    public LoginView() {

        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        H1 title = new H1("Sales Guru+");

        Paragraph subtitle = new Paragraph(
                "Sign in to your sales management account"
        );

        login.setAction("login");

        add(title, subtitle, login);
    }
   /**
     * beforeEnter - This method is called before the user enters the
     * login view. It checks if there is an error parameter in the URL
     * and sets the error state of the login form accordingly.
     *
     * Parameters:
     *      event - The BeforeEnterEvent that contains information about
     *      the navigation event.
     *
     * Returns: None
     */
    @Override
    public void beforeEnter(BeforeEnterEvent event) {

        if (event.getLocation()
                .getQueryParameters()
                .getParameters()
                .containsKey("error")) {

            login.setError(true);
        }
    }
}
