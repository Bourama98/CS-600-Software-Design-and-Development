/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * GrossTotalBar.java for the Sales Guru+ application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view.components;

import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class GrossTotalBar extends HorizontalLayout {


    private final Span amount = new Span("$0.00");
    /**
     * GrossTotalBar - Default constructor for the GrossTotalBar component.
     * This component is designed to display the gross total amount in a
     * visually appealing manner. It consists of a label and an amount
     * display, styled to match the application's theme.
     */
    public GrossTotalBar() {

        Span label = new Span("Gross Total");

        label.getStyle()
                .set("font-size", "calc(var(--aura-font-size-xl) * 1.125)")
                .set("font-weight", "700");

        amount.getStyle()
                .set("font-size", "calc(var(--aura-font-size-xl) * 1.75)")
                .set("font-weight", "700")
                .set("line-height", "1.1");

        add(label, amount);

        setWidthFull();
        setAlignItems(Alignment.CENTER);
        expand(label);

        getStyle()
                .set("background", "color-mix(in srgb, var(--aura-purple) 10%, white)")
                .set("color", "var(--sales-guru-purple-text)")
                .set("padding", "var(--vaadin-padding-l)")
                .set("border-radius", "var(--vaadin-radius-l)");
    }

    public void setTotal(String formattedTotal) {
        amount.setText(formattedTotal);
    }
}