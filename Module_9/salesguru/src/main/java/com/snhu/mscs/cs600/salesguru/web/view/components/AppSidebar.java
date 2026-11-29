/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * AppSidebar.java for the Sales Guru+ application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view.components;

import com.snhu.mscs.cs600.salesguru.web.view.AboutView;
import com.snhu.mscs.cs600.salesguru.web.view.CompaniesView;
import com.snhu.mscs.cs600.salesguru.web.view.ItemsView;
import com.snhu.mscs.cs600.salesguru.web.view.InvoicesView;

import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.spring.security.AuthenticationContext;

import org.springframework.security.core.context.SecurityContextHolder;

public class AppSidebar extends VerticalLayout {
   /**
     * Constructor for the AppSidebar class.
     *
     * @param authContext The AuthenticationContext used to determine
     *                    the authentication state of the user.
     */
    public AppSidebar(AuthenticationContext authContext) {

        setSizeFull();
        setPadding(true);
        setSpacing(true);
        addClassName("sales-guru-sidebar");

        VerticalLayout branding = createBranding();
        SideNav navigation = createNavigation(authContext);
        VerticalLayout account = createAccount(authContext);

        add(branding, navigation, account);
        expand(navigation);
    }
   /**
     * Creates the branding section of the sidebar.
     *
     * @return A VerticalLayout containing the branding elements.
     */
    private VerticalLayout createBranding() {

        H2 title = new H2("Sales Guru+");
        title.getStyle()
                .set("margin", "0")
                .set("font-size", "calc(var(--aura-font-size-xl) * 1.5)")
                .set("font-weight", "700")
                .set("color", "white");

        Span subtitle = new Span("Sales Management");
        subtitle.addClassName("sidebar-subtitle");
        subtitle.getStyle().set("color", "white");

        VerticalLayout text = new VerticalLayout(title, subtitle);
        text.setPadding(false);
        text.setSpacing(false);
        text.setWidth(null);

        Icon logo = VaadinIcon.BAR_CHART.create();
        logo.getStyle().set("--vaadin-icon-size", "40px").set("color", "white");
        HorizontalLayout titleRow = new HorizontalLayout(logo, text);
        titleRow.setAlignItems(Alignment.CENTER);

        VerticalLayout branding = new VerticalLayout(titleRow);

        branding.setPadding(true);
        branding.setSpacing(false);

        return branding;
    }
   /**
     * Creates the navigation section of the sidebar.
     *
     * @param authContext The AuthenticationContext used to determine
     *                    the authentication state of the user.
     * @return A SideNav containing the navigation items.
     */
    private SideNav createNavigation(AuthenticationContext authContext) {

        SideNav navigation = new SideNav();
        /** About is available to everyone.
         * */
        SideNavItem about = new SideNavItem("About", AboutView.class);
        about.setPrefixComponent(VaadinIcon.INFO_CIRCLE.create());

        navigation.addItem(about);

        /**
         * The following navigation items are only available to authenticated users.
         * If the user is not authenticated, they will not be able to see these items.
         */
        if (authContext.isAuthenticated()) {

        SideNavItem companies = new SideNavItem(
                "Companies", CompaniesView.class
        );
        companies.setPrefixComponent(
                VaadinIcon.BUILDING.create()
        );

        SideNavItem items = new SideNavItem(
                "Items", ItemsView.class
        );
        items.setPrefixComponent(
                VaadinIcon.TAG.create()
        );

        SideNavItem invoices = new SideNavItem(
                "Invoices", InvoicesView.class
        );
        invoices.setPrefixComponent(
                VaadinIcon.RECORDS.create()
        );
            navigation.addItem(companies, items, invoices);
      }

        navigation.setWidthFull();

        return navigation;
    }

    private VerticalLayout createAccount(
            AuthenticationContext authContext) {

        var authentication = SecurityContextHolder
                .getContext().getAuthentication();

        String username = authentication == null
                ? "User" : authentication.getName();

        Span userLabel = new Span(username);
        userLabel.getStyle().set("font-weight", "600");
        Span description = new Span("Authenticated User");
        description.addClassName("sidebar-subtitle");

        VerticalLayout userInfo = new VerticalLayout(
                userLabel, description
        );
        userInfo.setPadding(false);
        userInfo.setSpacing(false);
        Avatar avatarName = new Avatar();
        HorizontalLayout userRow = new HorizontalLayout(
                avatarName,
                userInfo
        );

        userRow.setWidthFull();
        userRow.setAlignItems(Alignment.CENTER);

        Button logout = new Button(
                "Logout",
                VaadinIcon.SIGN_OUT.create(),
                event -> authContext.logout()
        );

        logout.setWidthFull();
        logout.addClassName("sidebar-logout");

        VerticalLayout account = new VerticalLayout();
        if(authContext.isAuthenticated()) {
            account.add(userRow, logout);
        } else {
            Button login = new Button(
                    "Login",
                    VaadinIcon.SIGN_IN.create(),
                    event -> getUI().ifPresent(ui -> ui.navigate("login"))
            );

            login.setWidthFull();
            login.addClassName("sidebar-logout");

            account.add(login);
        }

        account.setWidthFull();
        account.setSpacing(true);
        account.setPadding(true);
        account.addClassName("sidebar-account");

        return account;
    }
}