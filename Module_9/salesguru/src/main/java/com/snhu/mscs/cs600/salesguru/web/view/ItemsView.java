/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * ItemsView.java for modeling the API response's results object.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.web.view;


import com.snhu.mscs.cs600.salesguru.application.SalesOrderService;
import com.snhu.mscs.cs600.salesguru.domain.item.Item;
import com.snhu.mscs.cs600.salesguru.web.view.components.ContentPanel;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.LumoUtility;
import jakarta.annotation.security.PermitAll;

@Route(value = "items", layout = MainLayout.class)
@PageTitle("Items | Sales Guru+")
@PermitAll
public class ItemsView extends VerticalLayout {
   /**
     * Constructor for the ItemsView class.
     *
     * @param service The SalesOrderService used to retrieve item data.
     */
    public ItemsView(SalesOrderService service) {

        setSizeFull();
        setPadding(true);
        setSpacing(true);
        addClassName("sales-guru-page");

        Grid<Item> grid = new Grid<>(Item.class, false);
        grid.addClassName("sales-guru-grid");

        grid.addColumn(Item::getItemNumber)
                .setHeader("Item #")
                .setSortable(true);

        grid.addColumn(Item::getDescription)
                .setHeader("Description")
                .setFlexGrow(1);

        grid.addColumn(Item::getCost)
                .setHeader("Cost");

        grid.addColumn(Item::getRetail)
                .setHeader("Retail");

        grid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
        grid.setItems(service.getAllItems());
        grid.setHeightFull();

        H3 title = new H3("Available Items");
        title.addClassNames(LumoUtility.Margin.NONE);

        ContentPanel panel = new ContentPanel();
        panel.add(title, grid);
        panel.expand(grid);

        add(panel);


        expand(panel);
    }
}
