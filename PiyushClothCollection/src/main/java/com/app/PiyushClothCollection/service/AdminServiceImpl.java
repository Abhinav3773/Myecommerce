package com.app.PiyushClothCollection.service;

import com.app.PiyushClothCollection.dto.OrderDTO;
import com.app.PiyushClothCollection.entity.*;
import com.app.PiyushClothCollection.repository.OrderRepository;
import com.app.PiyushClothCollection.repository.PaymentRepository;
import com.app.PiyushClothCollection.repository.ProductRepository;
import com.app.PiyushClothCollection.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdminServiceImpl implements AdminService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    // - Statistics (Total sales, Total Orders, Total Customers, Revenue)
    @Override
    public Map<String, String> dashboardStatistics() throws IOException {
        long totalOrders = orderRepository.count();
        long totalCustomers = userRepository.count();

        // Calculate total sales and revenue
        BigDecimal revenue = BigDecimal.ZERO;
        long totalSales = 0;
        for (Order order : orderRepository.findAll()) {
            revenue = revenue.add(order.getTotalAmount());
            totalSales += order.getOrderItems().stream()
                    .mapToLong(item -> item.getQuantity())
                    .sum();
        }

        Map<String, String> stats = new HashMap<>();
        stats.put("totalSales", String.valueOf(totalSales));
        stats.put("totalOrders", String.valueOf(totalOrders));
        stats.put("totalCustomers", String.valueOf(totalCustomers));
        stats.put("revenue", revenue.toString());
        return stats;
    }

    @Override
    public Map<String, String> dashboardSales(String year) throws IOException {
        System.out.println("Started");
        Map<String, BigDecimal> monthlySales = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH);

        for (Order order : orderRepository.findAll()) {
            String orderDateStr = order.getOrderDate();
            if (orderDateStr != null && !orderDateStr.isEmpty()) {
                try {
                    ZonedDateTime orderDate = ZonedDateTime.parse(orderDateStr, formatter);
                    if (String.valueOf(orderDate.getYear()).equals(year)) {
                        String monthKey = String.format("%02d", orderDate.getMonthValue());
                        monthlySales.put(monthKey, monthlySales.getOrDefault(monthKey, BigDecimal.ZERO)
                                .add(order.getTotalAmount() != null ? order.getTotalAmount() : BigDecimal.ZERO));
                    }
                } catch (Exception e) {
                    // Optionally log or handle parse exception
                }
            }
        }

        Map<String, String> result = new HashMap<>();
        for (int i = 1; i <= 12; i++) {
            String monthKey = String.format("%02d", i);
            result.put(monthKey, monthlySales.getOrDefault(monthKey, BigDecimal.ZERO).toString());
        }
        return result;
    }

    public Map<String,String> dashboardStockAlert() throws IOException {
        Map<String, String> lowStockProducts = new HashMap<>();
        int lowStockThreshold = 10; // Set your threshold

        for (Product product : productRepository.findAll()) {
            if (product.getProductVariants() != null) {
                for (ProductVariant variant : product.getProductVariants()) {
                    Integer stockQty = variant.getStockQty();
                    if (stockQty != null && stockQty <= lowStockThreshold) {
                        // You can include variant info if needed
                        String key = product.getProductId() + " | " + variant.getVariantId() +  " | " + product.getName(); // or product.getName() + " - " + variant.getName()
                        lowStockProducts.put(key, String.valueOf(stockQty));
                    }
                }
            }
        }
        return lowStockProducts;
    }

    @Override
    public List<Order> dashboardRecentOrders() throws IOException {
        List<Order> allOrders = orderRepository.findAll();
        allOrders.forEach(order -> System.out.println("Order createdAt: " + order.getCreatedAt()));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH);
        ZonedDateTime tenDaysAgo = ZonedDateTime.now().minusDays(10);

        return allOrders.stream()
                .filter(order -> {
                    String createdAt = order.getCreatedAt();
                    if (createdAt != null && !createdAt.isEmpty()) {
                        try {
                            ZonedDateTime orderDate = ZonedDateTime.parse(createdAt, formatter);
                            return !orderDate.isBefore(tenDaysAgo);
                        } catch (Exception e) {
                            System.out.println("Parse error for createdAt: " + createdAt);
                        }
                    }
                    return false;
                })
                .sorted((o1, o2) -> {
                    try {
                        ZonedDateTime d1 = ZonedDateTime.parse(o1.getCreatedAt(), formatter);
                        ZonedDateTime d2 = ZonedDateTime.parse(o2.getCreatedAt(), formatter);
                        return d2.compareTo(d1); // Descending
                    } catch (Exception e) {
                        return 0;
                    }
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<User> dashboardNewUsers() throws IOException{
        List<User> allUsers = userRepository.findAll();
        allUsers.forEach(user -> System.out.println("User createdAt: " + user.getCreatedAt()));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH);
        ZonedDateTime tenDaysAgo = ZonedDateTime.now().minusDays(10);

        return allUsers.stream()
                .filter(user -> {
                    String createdAt = user.getCreatedAt();
                    if (createdAt != null && !createdAt.isEmpty()) {
                        try {
                            ZonedDateTime userDate = ZonedDateTime.parse(createdAt, formatter);
                            return !userDate.isBefore(tenDaysAgo);
                        } catch (Exception e) {
                            System.out.println("Parse error for createdAt: " + createdAt);
                        }
                    }
                    return false;
                })
                .sorted((u1, u2) -> {
                    try {
                        ZonedDateTime d1 = ZonedDateTime.parse(u1.getCreatedAt(), formatter);
                        ZonedDateTime d2 = ZonedDateTime.parse(u2.getCreatedAt(), formatter);
                        return d2.compareTo(d1); // Descending
                    } catch (Exception e) {
                        return 0;
                    }
                })
                .collect(Collectors.toList());
    }




    @Override
    public Map<String, String> paymentStatics() throws IOException {
        List<Payment> allPayments = paymentRepository.findAll();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH);
        ZonedDateTime now = ZonedDateTime.now();
        ZonedDateTime startOfToday = now.toLocalDate().atStartOfDay(now.getZone());
        ZonedDateTime startOfMonth = now.withDayOfMonth(1).toLocalDate().atStartOfDay(now.getZone());

        BigDecimal todaysRevenue = BigDecimal.ZERO;
        BigDecimal monthsRevenue = BigDecimal.ZERO;
        int failedCount = 0, pendingCount = 0, refundCount = 0;

        for (Payment payment : allPayments) {
            String createdAt = payment.getCreatedAt();
            if (createdAt != null && !createdAt.isEmpty()) {
                try {
                    ZonedDateTime paymentDate = ZonedDateTime.parse(createdAt, formatter);
                    System.out.println("Payment createdAt: " + paymentDate);
                    if (!paymentDate.isBefore(startOfToday) && "SUCCESS".equalsIgnoreCase(payment.getStatus())) {
                        todaysRevenue = todaysRevenue.add(payment.getAmount() != null ? payment.getAmount() : BigDecimal.ZERO);
                    }
                    if (!paymentDate.isBefore(startOfMonth) && "SUCCESS".equalsIgnoreCase(payment.getStatus())) {
                        System.out.println("Inside month check");
                        monthsRevenue = monthsRevenue.add(payment.getAmount() != null ? payment.getAmount() : BigDecimal.ZERO);
                    }
                } catch (Exception e) {
                    // Optionally log parse errors
                }
            }
            String status = payment.getStatus();
            if ("FAILED".equalsIgnoreCase(status)) failedCount++;
            else if ("PENDING".equalsIgnoreCase(status)) pendingCount++;
            else if ("REFUND".equalsIgnoreCase(status) || "REFUNDED".equalsIgnoreCase(status)) refundCount++;
        }

        Map<String, String> stats = new HashMap<>();
        stats.put("todaysRevenue", todaysRevenue.toString());
        stats.put("monthsRevenue", monthsRevenue.toString());
        stats.put("failedPayments", String.valueOf(failedCount));
        stats.put("pendingPayments", String.valueOf(pendingCount));
        stats.put("refundPayments", String.valueOf(refundCount));
        return stats;
    }


}