//package com.snhu.mscs.cs600.salesguru.application;
//
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Profile;
//import org.springframework.jdbc.core.JdbcTemplate;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Configuration
//@Profile("demo-data")
//public class DemoSalesData {
//
//    @Bean
//    ApplicationRunner loadDemoSalesData(
//            SalesOrderService salesOrderService,
//            JdbcTemplate jdbcTemplate) {
//
//        return args -> {
//
//            // Prevent duplicate sample invoices on later startups.
//            if (!salesOrderService.getAllInvoices().isEmpty()) {
//                return;
//            }
//
//            // Select a real company/representative pair.
//            List<long[]> representatives = jdbcTemplate.query(
//                    """
//                    SELECT customer_number, representative_id
//                    FROM representative
//                    ORDER BY representative_id
//                    LIMIT 1
//                    """,
//                    (rs, rowNum) -> new long[]{
//                            rs.getLong("customer_number"),
//                            rs.getLong("representative_id")
//                    }
//            );
//
//            if (representatives.isEmpty()) {
//                throw new IllegalStateException(
//                        "No representatives available for sample invoices");
//            }
//
//            long[] selected = representatives.getFirst();
//
//            var item1 = salesOrderService.createItem(
//                    "Demo Notebook", 51.00f, 12.00f);
//
//            var item2 = salesOrderService.createItem(
//                    "Demo Pen", 23.00f, 5.00f);
//
//            salesOrderService.createInvoice(
//                    selected[0],
//                    selected[1],
//                    LocalDate.now(),
//                    List.of(
//                            new SalesOrderService.LineItemRequest(
//                                    item1.getItemNumber(), 4, 0.0f),
//                            new SalesOrderService.LineItemRequest(
//                                    item2.getItemNumber(), 9, 10.0f)
//                    )
//            );
//        };
//    }
//}