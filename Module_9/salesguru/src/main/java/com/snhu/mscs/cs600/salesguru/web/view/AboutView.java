/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * AboutView.java for the About page of the Sales Guru+ application.
 * @author: Bourama Mangara, AI Assistant
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view;

import com.snhu.mscs.cs600.salesguru.web.view.components.ContentPanel;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route(value = "", layout = MainLayout.class)
@AnonymousAllowed
@Menu(order = 0, icon = "vaadin:clipboard-check", title = "About")
public class AboutView extends VerticalLayout {

    /**
     * Constructor for the AboutView class.
     * Initializes the layout and content of the About page.
     */
    public AboutView() {
        addClassNames("sales-guru-page", "about-view");
        setWidthFull();
        setPadding(false);
        setSpacing(false);
        setAlignItems(Alignment.CENTER);

        VerticalLayout content = new VerticalLayout();
        content.addClassName("about-content");
        content.setWidthFull();
        content.setPadding(false);
        content.setSpacing(false);

        VerticalLayout welcome = section();
        welcome.addClassName("about-welcome");
        welcome.add(
                new H1("Welcome to Sales Guru+"),
                new H2("Smarter Sales. Simpler Management."),
                new Paragraph("Sales Guru+ is a modern sales management application that brings "
                        + "companies, representatives, products, and invoices together in one organized "
                        + "workspace. It helps users access and understand business information through "
                        + "a clean, reliable, and easy-to-use interface.")
        );
        HorizontalLayout reassurance = new HorizontalLayout(
                accentIcon(VaadinIcon.CHECK_CIRCLE), new Span("Organized. Secure. Easy to use.")
        );
        reassurance.addClassName("about-reassurance");
        reassurance.setAlignItems(Alignment.CENTER);
        welcome.add(reassurance);

        VerticalLayout features = section();
        features.add(new H2("Everything You Need, All in One Place"));
        Div cards = new Div(
                feature(VaadinIcon.BUILDING, "Company Management",
                        "Browse company information and view the sales representatives associated with each business."),
                feature(VaadinIcon.USERS, "Sales Representatives",
                        "Access representative information, including names, salutations, and direct-line contact details."),
                feature(VaadinIcon.PACKAGE, "Product Catalog",
                        "Explore available products, descriptions, costs, and retail prices in one organized catalog."),
                feature(VaadinIcon.RECORDS, "Invoice Tracking",
                        "Review invoices, purchased items, quantities, discounts, and calculated totals.")
        );
        cards.addClassName("about-features");
        features.add(cards);

        VerticalLayout technology = section();
        technology.add(new H2("Built with Modern Technology"));
        FlexLayout badges = new FlexLayout();
        badges.addClassName("about-technology");
        for (String name : new String[] {
                "Java 27", "Spring Boot 4.1.1", "Vaadin 25", "PostgreSQL", "Spring Security", "REST APIs"
        }) {
            badges.add(new Span(name));
        }
        technology.add(badges);

        VerticalLayout project = section();
        project.add(
                new H2("About the Project"),
                new Paragraph("Sales Guru+ was developed as part of the CS-600 Software Design and "
                        + "Development graduate course at Southern New Hampshire University."),
                new Paragraph("The project demonstrates practical software engineering principles, including "
                        + "separation of concerns, domain modeling, database integration, reusable user interface "
                        + "components, secure authentication, and maintainable application design.")
        );

        VerticalLayout start = section();
        start.addClassName("about-start");
        start.add(
                new H2("Ready to explore Sales Guru+?"),
                new Paragraph("Sign in to explore company records, browse products, and review sales invoices.")
        );

        content.add(welcome, features, technology, project, start);
        add(content);
    }

    private VerticalLayout section() {
        VerticalLayout section = new VerticalLayout();
        section.addClassName("about-section");
        section.setWidthFull();
        section.setPadding(false);
        section.setSpacing(false);
        return section;
    }

    private ContentPanel feature(VaadinIcon symbol, String title, String description) {
        ContentPanel card = new ContentPanel();
        card.addClassName("about-feature");
        HorizontalLayout heading = new HorizontalLayout(accentIcon(symbol), new H3(title));
        heading.setAlignItems(Alignment.CENTER);
        card.add(heading, new Paragraph(description));
        return card;
    }

    private Icon accentIcon(VaadinIcon symbol) {
        Icon icon = symbol.create();
        icon.getStyle().set("color", "var(--sales-guru-purple-text)");
        return icon;
    }
}
