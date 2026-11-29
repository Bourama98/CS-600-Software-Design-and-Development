/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * MainLayout.java for the Sales Guru+ application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view;

import com.snhu.mscs.cs600.salesguru.web.view.components.AppSidebar;
import com.snhu.mscs.cs600.salesguru.web.view.components.ViewToolbar;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.spring.security.AuthenticationContext;


@AnonymousAllowed
public class MainLayout extends AppLayout
        implements AfterNavigationObserver {

    private final ViewToolbar banner;
   /**
     * MainLayout - This is the constructor for the MainLayout class. It is used to
     * create the layout for the application. It is called when the application is
     * first loaded and when the user navigates to a new view.
     *
     * @param authContext AuthenticationContext - The authentication context for the
     *                    application. This is used to determine if the user is
     *                    authenticated and to get the user's information.
     */
    public MainLayout(AuthenticationContext authContext) {

        setPrimarySection(Section.DRAWER);
        addClassName("sales-guru-layout");

        addToDrawer(new AppSidebar(authContext));

        DrawerToggle toggle = new DrawerToggle();
        banner = new ViewToolbar(toggle);

        addToNavbar(banner);
    }
    /**
     * afterNavigation - This method is called after the navigation has been
     * completed. It is used to update the banner with the appropriate title
     * and description based on the current view.
     *
     * @param event AfterNavigationEvent - The event that triggered this method.
     */
    @Override
    public void afterNavigation(AfterNavigationEvent event) {

        String path = event.getLocation().getPath();

        switch (path) {
            case "companies" -> banner.setPage(
                    "Companies",
                    "View companies and their representatives."
            );

            case "items" -> banner.setPage(
                    "Items",
                    "View products available for sale."
            );
            case "invoices" -> banner.setPage(
                    "Invoices",
                    "View invoices, line items, and totals."
            );

            default -> banner.setPage(
                    "About",
                    "View information about the Sales Guru+ application."
            );
        }
    }
}