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
 * Imports to support the Vaadin flow UI.
 */
import com.snhu.mscs.cs600.module5.base.ui.component.SecurityService;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Layout
@AnonymousAllowed
public final class MainLayout extends AppLayout
        implements AfterNavigationObserver {

    private final SecurityService securityService;
    private final SideNav navigation = new SideNav();
    private HorizontalLayout header;

    /**
     * Constructor for the MainLayout class.
     * @param securityService The security service used for authentication and authorization.
     *
     */
    public MainLayout(SecurityService securityService) {
        this.securityService = securityService;

        addClassName("module5-layout");

        // Place the header above the sidebar.
        setPrimarySection(Section.NAVBAR);

        createHeader();
        createDrawer();
        updateNavigation();
    }
    /**
     * Creates the header section of the layout.
     * This method sets up the application logo, name, author name, and logout button (if the user is logged in).
     */
    private void createHeader() {

        var logo = VaadinIcon.OPEN_BOOK.create();
        logo.setSize("38px");
        logo.getStyle().set("color", "#2563eb");

        var appName = new Span("Module5");
        appName.getStyle()
                .set("font-size", "24px")
                .set("font-weight", "600");

        var authorName = new Span("Bourama Mangara");
        authorName.getStyle()
                .set("color", "#676896");

        header = new HorizontalLayout();
        header.addClassName("module5-header");

        header.setWidthFull();
        header.setAlignItems(FlexComponent.Alignment.CENTER);
        header.setSpacing(true);
        header.setPadding(false);

        header.getStyle()
                .set("padding", "16px 32px")
                .set("box-sizing", "border-box")
                .set("background-color", "#f5f5f5");

        // Place the application name on the left.
        header.add(logo, appName);

        // Push the username to the right.
        header.add(authorName);
        header.expand(appName);

        if (securityService.getAuthenticatedUser() != null) {
            Button logout = new Button(
                    VaadinIcon.SIGN_OUT.create(),
                    event -> securityService.logout()
            );
            logout.getElement().setAttribute(
                    "aria-label", "Logout");
            logout.getElement().setAttribute(
                    "title", "Logout");

            header.add(logout);
        }

        addToNavbar(header);
    }
    /**
     * Creates the drawer section of the layout.
     * This method sets up the navigation menu with links to different views based on the user's authentication status.
     */
    private void createDrawer() {

        H3 title = new H3("Navigation");
        title.getStyle()
                .set("font-size", "16px")
                .set("margin", "0 0 16px 0");

        navigation.setWidthFull();

        VerticalLayout drawerContent = new VerticalLayout();
        drawerContent.addClassName("module5-drawer");
        drawerContent.setPadding(false);
        drawerContent.setSpacing(false);
        drawerContent.setWidthFull();

        drawerContent.add(navigation);

        addToDrawer(new Scroller(drawerContent));
    }

    /**
     * Updates the navigation menu based on the user's authentication status.
     * This method clears the existing navigation items and adds new ones accordingly.
     */
    private void updateNavigation() {

        navigation.removeAll();

        boolean isLoggedIn =
                securityService.getAuthenticatedUser() != null;

        // About is always visible.
        navigation.addItem(new SideNavItem(
                "About",
                "",
                VaadinIcon.INFO_CIRCLE.create()
        ));

        if (isLoggedIn) {
            navigation.addItem(new SideNavItem(
                    "Books List",
                    "books",
                    VaadinIcon.BOOK.create()
            ));
        } else {
            navigation.addItem(new SideNavItem(
                    "Login",
                    "login",
                    VaadinIcon.SIGN_IN.create()
            ));
        }
    }

    /**
     * Called after navigation has occurred.
     * This method updates the navigation menu to reflect the current user's authentication status.
     *
     * @param event The navigation event.
     */
    @Override
    public void afterNavigation(AfterNavigationEvent event) {
        updateNavigation();
    }
}
