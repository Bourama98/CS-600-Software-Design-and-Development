/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * InvoiceListPanel.java for creating a reusable UI component to display a list of invoices.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view.components;

import com.snhu.mscs.cs600.salesguru.domain.invoice.Invoice;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.value.ValueChangeMode;

import java.util.List;
import java.util.function.Consumer;

public class InvoiceListPanel extends ContentPanel {

    private final Grid<Invoice> grid =
            new Grid<>(Invoice.class, false);

    private final List<Invoice> invoices;
    /**
     * InvoiceListPanel - Constructor for the InvoiceListPanel class.
     *
     * Purpose:
     *      The purpose of this constructor is to initialize the InvoiceListPanel
     *      with a list of invoices and a callback function to handle invoice selection.
     *
     * Parameters:
     *      List<Invoice> invoices - A list of invoices to be displayed in the grid.
     *      Consumer<Invoice> onSelect - A callback function that will be invoked when an invoice is selected.
     */
    public InvoiceListPanel(
            List<Invoice> invoices,
            Consumer<Invoice> onSelect) {

        this.invoices = invoices;

        setSizeFull();
        setMinHeight("0");

        H3 title = new H3("Invoice List");
        title.getStyle()
                .set("margin", "0")
                .set("font-size", "calc(var(--aura-font-size-xl) * 1.5)")
                .set("font-weight", "700");

        Icon icon = VaadinIcon.LIST.create();
        icon.getStyle().set("--vaadin-icon-size", "calc(var(--aura-font-size-xl) * 1.5)");
        HorizontalLayout heading = new HorizontalLayout(icon, title);
        heading.setAlignItems(Alignment.CENTER);

        configureGrid(onSelect);

        ListDataProvider<Invoice> provider =
                new ListDataProvider<>(invoices);

        grid.setDataProvider(provider);

        TextField search = new TextField();
        search.setPlaceholder("Search invoices...");
        search.setPrefixComponent(
                VaadinIcon.SEARCH.create()
        );
        search.setWidthFull();
        search.setValueChangeMode(ValueChangeMode.EAGER);

        search.addValueChangeListener(event -> {
            String keyword = event.getValue().trim();

            provider.setFilter(invoice ->
                    String.valueOf(invoice.getInvoiceNumber())
                            .contains(keyword)
                            || String.valueOf(invoice.getCustomerNumber())
                            .contains(keyword)
                            || String.valueOf(invoice.getRepresentativeId())
                            .contains(keyword)
            );
        });

        add(heading, search, grid);
        expand(grid);
    }
    /**
     * configureGrid - Configures the grid component to display invoice data.
     *
     * Purpose:
     *      The purpose of this method is to set up the grid with columns for invoice number,
     *      customer number, representative ID, and date of sale. It also configures selection
     *      behavior and styling for the grid.
     *
     * Parameters:
     *      Consumer<Invoice> onSelect - A callback function that will be invoked when an invoice is selected.
     */
    private void configureGrid(Consumer<Invoice> onSelect) {

        grid.addClassName("sales-guru-grid");
        grid.addColumn(Invoice::getInvoiceNumber)
                .setHeader("Invoice #")
                .setSortable(true);

        grid.addColumn(Invoice::getCustomerNumber)
                .setHeader("Customer #");

        grid.addColumn(Invoice::getRepresentativeId)
                .setHeader("Rep ID");

        grid.addColumn(Invoice::getDateOfSale)
                .setHeader("Date of Sale");

        grid.addThemeVariants(
                GridVariant.LUMO_ROW_STRIPES
        );

        grid.setSelectionMode(Grid.SelectionMode.SINGLE);
        grid.setHeightFull();
        grid.setMinHeight("0");

        grid.addSelectionListener(event ->
                event.getFirstSelectedItem()
                        .ifPresent(onSelect)
        );
    }
   /**
     * selectFirst - Selects the first invoice in the grid if available.
     *
     * Purpose:
     *      The purpose of this method is to programmatically select the first invoice
     *      in the grid, allowing for a default selection when the panel is displayed.
     */
    public void selectFirst() {
        if (!invoices.isEmpty()) {
            grid.select(invoices.getFirst());
        }
    }
}