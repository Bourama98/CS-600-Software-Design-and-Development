/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * DemoSalesDataFifty.java for seeding the application with 50 sample invoices.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.application;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDate;
import java.util.List;

@Configuration
@Profile("demo-data")
public class DemoSalesDataFifty {

    private static final int INVOICE_COUNT = 50;

    @Bean
    ApplicationRunner loadDemoSalesData(
            SalesOrderService salesOrderService,
            JdbcTemplate jdbcTemplate) {

        return args -> {
             // Preserve the original safeguard: seed only an empty invoice database.
            if (!salesOrderService.getAllInvoices().isEmpty()) {
                return;
            }

            // Use real customer/representative relationships, not invented IDs.
            List<long[]> representatives = jdbcTemplate.query(
                    """
                    SELECT DISTINCT customer_number, representative_id
                    FROM representative
                    WHERE customer_number IS NOT NULL
                      AND representative_id IS NOT NULL
                    ORDER BY representative_id, customer_number
                    """,
                    (rs, rowNum) -> new long[]{
                            rs.getLong("customer_number"),
                            rs.getLong("representative_id")
                    }
            );

            if (representatives.isEmpty()) {
                throw new IllegalStateException(
                        "No representatives available for sample invoices");
            }

            // A small, reusable demo catalog. Cost precedes retail price.
            var notebook = salesOrderService.createItem("Demo Notebook", 6.00f, 12.00f);
            var pen = salesOrderService.createItem("Demo Pen", 2.00f, 5.00f);
            var folder = salesOrderService.createItem("Demo Folder", 3.50f, 8.00f);
            var planner = salesOrderService.createItem("Demo Planner", 9.00f, 19.00f);
            var deskSet = salesOrderService.createItem("Demo Desk Set", 15.00f, 32.00f);

            var itemNumbers = List.of(
                    notebook.getItemNumber(), pen.getItemNumber(),
                    folder.getItemNumber(), planner.getItemNumber(),
                    deskSet.getItemNumber()
            );

            for (int i = 0; i < INVOICE_COUNT; i++) {
                long[] selected = representatives.get(i % representatives.size());
                int first = i % itemNumbers.size();
                int second = (i + 2) % itemNumbers.size();
                int third = (i + 4) % itemNumbers.size();

                salesOrderService.createInvoice(
                        selected[0],
                        selected[1],
                        LocalDate.now().minusDays(INVOICE_COUNT - 1L - i),
                        List.of(
                                new SalesOrderService.LineItemRequest(
                                        itemNumbers.get(first), 1 + i % 5, 0.0f),
                                new SalesOrderService.LineItemRequest(
                                        itemNumbers.get(second), 2 + i % 4, (i % 3) * 5.0f),
                                new SalesOrderService.LineItemRequest(
                                        itemNumbers.get(third), 1 + i % 3, 0.0f)
                        )
                );
            }
        };
    }
}