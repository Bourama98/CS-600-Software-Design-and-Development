/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * InvoicesView.java for modeling the Invoices view of the Sales Guru+ application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view;

import com.snhu.mscs.cs600.salesguru.application.SalesOrderService;
import com.snhu.mscs.cs600.salesguru.web.view.components.InvoiceDetailsPanel;
import com.snhu.mscs.cs600.salesguru.web.view.components.InvoiceListPanel;

import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.PermitAll;

@Route(value = "invoices", layout = MainLayout.class)
@PageTitle("Invoices | Sales Guru+")
@PermitAll
public class InvoicesView extends VerticalLayout {
   /**
     * InvoicesView -
     *
     * Purpose:
     *      The purpose of this class is to provide the UI view for data
     *      that has been retrieved from a database. This view creates a
     *      table based on data from that database and displays it to the
     *      user in an easily understood fashion.
     *
     * Extends:
     *      VeritcalLayout - A basic layout structure where items are added to
     *      the canvas in a vertical orientation.
     *
     * Class Level Annotations:
     *      @Route - This tells the Vaadin framework what the URL path is
     *      relative to our base URL. "" is the default route for the
     *      application.
     *      @PermitAll - Annotation that indicates that this page is available
     *      to all users who have been  authenticated to the application
     */
    public InvoicesView(SalesOrderService service) {

        setSizeFull();
        setMinHeight("0");
        setPadding(true);
        setSpacing(false);
        addClassName("sales-guru-page");

        InvoiceDetailsPanel details =
                new InvoiceDetailsPanel(service);

        InvoiceListPanel list = new InvoiceListPanel(
                service.getAllInvoices(),
                details::showInvoice
        );

        HorizontalLayout content =
                new HorizontalLayout(list, details);

        content.setSizeFull();
        content.setMinHeight("0");
        content.setMinWidth("0");
        content.setPadding(false);
        content.setSpacing(true);

        content.setFlexGrow(2, list);
        content.setFlexGrow(3, details);

        add(content);
        expand(content);

        list.selectFirst();
    }
}