/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * ContentPanel.java for the Sales Guru+ application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view.components;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class ContentPanel extends VerticalLayout {
    public ContentPanel() {
        setWidthFull();
        setMinWidth("0");
        setMinHeight("0");
        setSpacing(true);

        getStyle()
                .set("background", "var(--vaadin-background-color)")
                .set("border", "1px solid var(--vaadin-border-color-secondary)")
                .set("border-radius", "var(--vaadin-radius-l)")
                .set("box-shadow", "var(--aura-shadow-xs)")
                .set("padding", "var(--vaadin-padding-l)");
    }
}
