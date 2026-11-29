/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * InvoiceDetailsPanel.java for modeling the InvoiceDetailsPanel class.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view.components;

import com.snhu.mscs.cs600.salesguru.application.SalesOrderService;
import com.snhu.mscs.cs600.salesguru.domain.invoice.Invoice;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class InvoiceDetailsPanel extends ContentPanel {

    private final SalesOrderService service;
    private final InvoiceHeader header = new InvoiceHeader();
    private final GrossTotalBar totalBar = new GrossTotalBar();

    private final Span customer = new Span("-");
    private final Span representative = new Span("-");
    private final Span saleDate = new Span("-");

    private final Grid<SalesOrderService.InvoiceLineDetail> lines =
            new Grid<>(SalesOrderService.InvoiceLineDetail.class, false);
   /**
     * InvoiceDetailsPanel - This constructor initializes the InvoiceDetailsPanel with the provided SalesOrderService.
     * It sets up the layout, styling, and components for displaying invoice details, including customer information,
     * representative, sale date, line items, and total amount.
     *
     * @param service The SalesOrderService used to retrieve invoice details and totals.
     */
    public InvoiceDetailsPanel(SalesOrderService service) {

        this.service = service;

        setSizeFull();
        setMinHeight("0");
        setPadding(false);
        getStyle().set("padding", "0");
        setSpacing(false);

        getStyle().set("overflow", "hidden");

        HorizontalLayout information = new HorizontalLayout(
                info(VaadinIcon.BUILDING, "Customer", customer),
                info(VaadinIcon.USER, "Representative", representative),
                info(VaadinIcon.CALENDAR, "Date of Sale", saleDate)
        );

        information.setWidthFull();

        information.getChildren().forEach(
                component -> information.setFlexGrow(1, component)
        );

        H3 lineHeading = new H3("Line Items");
        lineHeading.getStyle().set("margin", "0");
        lineHeading.getStyle().set("color", "var(--sales-guru-purple-text)");
        HorizontalLayout lineTitle = new HorizontalLayout(
                infoIcon(VaadinIcon.LINES_LIST), lineHeading
        );
        lineTitle.setAlignItems(Alignment.CENTER);

        configureGrid();

        VerticalLayout body = new VerticalLayout(
                information,
                lineTitle,
                lines,
                totalBar
        );

        body.setWidthFull();
        body.setMinHeight("0");
        body.setPadding(true);
        //body.setSpacing(true);
        body.expand(lines);

        add(header, body);
        expand(body);
    }
   /**
     * info - This method creates a horizontal layout containing an icon, label, and value for displaying information.
     * It is used to display customer information, representative, and sale date in the InvoiceDetailsPanel.
     *
     * @param icon  The VaadinIcon to be displayed alongside the label and value.
     * @param label The label describing the information being displayed.
     * @param value The Span containing the value to be displayed.
     * @return A HorizontalLayout containing the icon, label, and value.
     */
    private HorizontalLayout info(VaadinIcon icon, String label, Span value) {

        Span caption = new Span(label);
        caption.getStyle().set(
                "color", "var(--sales-guru-purple-text)"
        );

        VerticalLayout box = new VerticalLayout(caption, value);
        box.setPadding(false);
        box.setSpacing(false);

        HorizontalLayout section = new HorizontalLayout(infoIcon(icon), box);
        section.setAlignItems(Alignment.START);
        return section;
    }

    private Icon infoIcon(VaadinIcon icon) {
        Icon result = icon.create();
        result.getStyle().set("color", "var(--sales-guru-purple-text)");
        return result;
    }
   /**
     * configureGrid - This method is used to configure the grid that displays the line items of an invoice.
     * It sets up the columns, headers, and styling for the grid.
     */
    private void configureGrid() {

        lines.addClassName("sales-guru-grid");
        lines.addColumn(
                SalesOrderService.InvoiceLineDetail::lineItemId
        ).setHeader("Line ID");

        lines.addColumn(
                SalesOrderService.InvoiceLineDetail::description
        ).setHeader("Description").setFlexGrow(1);

        lines.addColumn(
                SalesOrderService.InvoiceLineDetail::quantity
        ).setHeader("Qty");

        lines.addColumn(line -> money(line.retailPrice()))
                .setHeader("Retail");

        lines.addColumn(line -> money(line.grossAmount()))
                .setHeader("Line Total");

        lines.addThemeVariants(
                GridVariant.LUMO_ROW_STRIPES,
                GridVariant.LUMO_COLUMN_BORDERS
        );

        lines.setHeightFull();
        lines.setMinHeight("0");
    }
   /**
     * showInvoice - This method is used to display the details of a specific invoice
     * in the InvoiceDetailsPanel. It updates the header, customer information, representative,
     * sale date, line items, and total amount based on the provided Invoice object.
     *
     * @param invoice The Invoice object containing the details to be displayed.
     */
    public void showInvoice(Invoice invoice) {

        Integer number = invoice.getInvoiceNumber();

        header.setInvoiceNumber(number);

        customer.setText(
                String.valueOf(invoice.getCustomerNumber())
        );

        representative.setText(
                String.valueOf(invoice.getRepresentativeId())
        );

        saleDate.setText(
                String.valueOf(invoice.getDateOfSale())
        );

        lines.setItems(service.getInvoiceDetails(number));

        String total = money(
                service.getInvoiceGrossTotal(number)
        );

        header.setTotal(total);
        totalBar.setTotal(total);
    }

    private String money(BigDecimal value) {
        return "$" + value
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString();
    }
}