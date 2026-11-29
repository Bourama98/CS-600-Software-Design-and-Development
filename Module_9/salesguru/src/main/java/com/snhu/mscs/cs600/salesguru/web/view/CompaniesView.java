/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * CompaniesView.java for displaying a list of companies and their representatives.
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view;

import com.snhu.mscs.cs600.salesguru.domain.company.Company;
import com.snhu.mscs.cs600.salesguru.domain.representative.Representative;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.CompanyRepository;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.RepresentativeRepository;
import com.snhu.mscs.cs600.salesguru.web.view.components.ContentPanel;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.LumoUtility;
import jakarta.annotation.security.PermitAll;

import java.util.List;
import java.util.Objects;

@Route(value = "companies", layout = MainLayout.class)
@PageTitle("Companies | Sales Guru+")
@PermitAll
public class CompaniesView extends VerticalLayout {
    /**
     * Constructor for CompaniesView.
     *
     * @param companyRepository        Repository for accessing company data.
     * @param representativeRepository Repository for accessing representative data.
     */
    public CompaniesView(
            CompanyRepository companyRepository,
            RepresentativeRepository representativeRepository) {

        setSizeFull();
        setPadding(true);
        setSpacing(false);
        setMinHeight("0");
        addClassName("sales-guru-page");
        getStyle().set("overflow", "hidden");

        Grid<Company> companies = new Grid<>(Company.class, false);
        companies.addClassName("sales-guru-grid");
        companies.addColumn(Company::getCustomerNumber)
                .setHeader("Customer #").setSortable(true);
        companies.addColumn(Company::getName)
                .setHeader("Company Name");
        companies.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);

        List<Company> allCompanies = companyRepository.findAll();
        var dataView = companies.setItems(allCompanies);
        companies.setHeight("405px");
       /**
         * Create a search field to filter the list of companies.
         */
        TextField search = new TextField();
        search.setPlaceholder("Search companies...");
        search.setPrefixComponent(VaadinIcon.SEARCH.create());
        search.setWidthFull();
        search.setValueChangeMode(ValueChangeMode.EAGER);
        search.addValueChangeListener(event -> {
            String text = event.getValue().toLowerCase().trim();
            dataView.setFilter(company ->
                    String.valueOf(company.getCustomerNumber())
                            .contains(text)
                            || String.valueOf(company.getName())
                            .toLowerCase().contains(text));
        });

        ContentPanel listPanel = new ContentPanel();
        H3 listTitle = new H3("Company List");
        listTitle.addClassNames(LumoUtility.Margin.NONE);
        listPanel.add(listTitle, search, companies);
        listPanel.expand(companies);
       /**
         * Create a grid to display the representatives for the selected company.
         */
        Grid<Representative> representatives =
                new Grid<>(Representative.class, false);
        representatives.addColumn(Representative::getRepresentativeId)
                .setHeader("Rep ID").setWidth("65px").setFlexGrow(1).setSortable(true);
        representatives.addColumn(Representative::getSalutation)
                .setHeader("Title").setWidth("55px").setFlexGrow(1).setSortable(true);
        representatives.addColumn(Representative::getFirst)
                .setHeader("First").setWidth("80px").setFlexGrow(2).setSortable(true);
        representatives.addColumn(Representative::getMiddle)
                .setHeader("Middle").setWidth("65px").setFlexGrow(1).setSortable(true);
        representatives.addColumn(Representative::getLast)
                .setHeader("Last").setWidth("80px").setFlexGrow(2).setSortable(true);
        representatives.addColumn(Representative::getDirectLine)
                .setHeader("Direct Line").setWidth("120px").setFlexGrow(2).setSortable(true);
        representatives.addClassName("sales-guru-grid");
        representatives.setHeight("450px");
        representatives.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
       /**
         * Create a panel to display the representatives for the selected company.
         */
        H3 detailsTitle = new H3("Select a company");
        detailsTitle.addClassNames(LumoUtility.Margin.NONE);

        var companyIcon = VaadinIcon.BUILDING.create();
        companyIcon.getStyle()
                .set("color", "var(--vaadin-text-color)")
                .set("--vaadin-icon-size", "calc(var(--aura-font-size-xl) * 1.15)");
        HorizontalLayout detailsHeading = new HorizontalLayout(companyIcon, detailsTitle);
        detailsHeading.setAlignItems(Alignment.CENTER);

        ContentPanel detailsPanel = new ContentPanel();
        detailsPanel.add(detailsHeading, representatives);
        detailsPanel.expand(representatives);

        List<Representative> allReps =
                representativeRepository.findAll();

        companies.addSelectionListener(event ->
                event.getFirstSelectedItem().ifPresent(company -> {
                    detailsTitle.setText(
                            "Representatives for " + company.getName());

                    representatives.setItems(allReps.stream()
                            .filter(rep -> Objects.equals(
                                    String.valueOf(rep.getCustomerNumber()),
                                    String.valueOf(company.getCustomerNumber())))
                            .toList());
                }));
       /**
         * Create a horizontal layout to display the list of companies and the
         * representatives for the selected company.
         */
        HorizontalLayout content =
                new HorizontalLayout(listPanel, detailsPanel);
        content.setSizeFull();
        content.setMinWidth("0");
        content.setFlexGrow(2, listPanel);
        content.setFlexGrow(3, detailsPanel);

        add(content);

        expand(content);

        if (!allCompanies.isEmpty()) {
            companies.select(allCompanies.getFirst());
        }
    }

}