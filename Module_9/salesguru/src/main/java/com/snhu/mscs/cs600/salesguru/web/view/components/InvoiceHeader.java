/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * InvoiceHeader.java for creating a reusable UI component to be used as a header for the invoice view.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view.components;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class InvoiceHeader extends HorizontalLayout {
    private final H2 title = new H2("Select an invoice");
    private final Span total = new Span("Total: $0.00");
   /**
     * InvoiceHeader - Class that is designed to create a reusable UI object to be used
     * as a header for the invoice view. This will aggregate one or more components
     * and group them so that they can be presented and manipulated as a group.
     */
    public InvoiceHeader() {

        title.getStyle()
                .set("margin", "0")
                .set("font-size", "calc(var(--aura-font-size-xl) * 1.5)")
                .set("font-weight", "700")
                .set("color", "white");
        total.getStyle()
                .set("font-size", "var(--aura-font-size-xl)")
                .set("font-weight", "700")
                .set("background", "var(--aura-accent-contrast-color-light)")
                .set("color", "var(--aura-accent-text-color-light)")
                .set("padding", "var(--vaadin-padding-s)")
                .set("border-radius", "9999px")
                .set("white-space", "nowrap");

        Icon icon = VaadinIcon.RECORDS.create();
        icon.getStyle()
                .set("--vaadin-icon-size", "calc(var(--aura-font-size-xl) * 1.5)")
                .set("color", "white");
        add(icon, title, total);

        setWidthFull();
        setAlignItems(Alignment.CENTER);
        expand(title);

        getStyle()
                .set("background", "linear-gradient(to right, color-mix(in srgb, var(--aura-purple) 85%, var(--aura-neutral-light)), color-mix(in srgb, var(--aura-blue) 55%, var(--aura-neutral-light)))")
                .set("color", "white")
                .set("padding", "var(--vaadin-padding-m)")
                .set("border-radius", "0");
    }

    public void setInvoiceNumber(Integer number) {
        title.setText("Invoice #" + number);
    }

    public void setTotal(String formattedTotal) {
        total.setText("Total: " + formattedTotal);
    }
}