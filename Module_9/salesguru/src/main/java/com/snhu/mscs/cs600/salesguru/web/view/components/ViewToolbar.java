/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * ViewToolbar.java for modeling the ViewToolbar component of the Sales Guru application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view.components;

import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

@CssImport("./sales-guru-theme.css")
public class ViewToolbar extends VerticalLayout {

    private final H1 title = new H1();
    private final Paragraph subtitle = new Paragraph();
    /**
     * ViewToolbar - Class that is designed to create a reusable UI object to be used
     * as a toolbar throughout our UI. This will aggregate one or more components
     * and group them so that they can be presented and manipulated as a group.
     * @param toggle DrawerToggle component for toggling the sidebar.
     */
    public ViewToolbar(DrawerToggle toggle) {

        addClassName("page-banner");

        title.getStyle()
                .set("margin", "0")
                .set("color", "inherit");

        subtitle.getStyle()
                .set("margin", "0")
                .set("color", "inherit");

        toggle.getStyle()
                .set("color", "inherit")
                .set("flex-shrink", "0");

        VerticalLayout headingText = new VerticalLayout(title, subtitle);
        headingText.setPadding(false);
        headingText.setSpacing(false);
        headingText.setMinWidth("0");

        HorizontalLayout heading =
                new HorizontalLayout(toggle, headingText);

        heading.setAlignItems(Alignment.CENTER);
        heading.setSpacing(true);
        heading.setWidthFull();

        add(heading);

        setWidthFull();
        setPadding(false);
        setSpacing(false);
        setJustifyContentMode(JustifyContentMode.CENTER);
    }

    public void setPage(String pageTitle, String description) {
        title.setText(pageTitle);
        subtitle.setText(description);
    }
}