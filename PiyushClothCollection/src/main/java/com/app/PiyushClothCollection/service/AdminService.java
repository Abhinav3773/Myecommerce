package com.app.PiyushClothCollection.service;

import com.app.PiyushClothCollection.dto.OrderDTO;
import com.app.PiyushClothCollection.entity.Order;
import com.app.PiyushClothCollection.entity.User;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface AdminService {

    public Map<String, String> dashboardStatistics() throws IOException;

    public Map<String, String> dashboardSales(String year) throws IOException;

    public Map<String,String> dashboardStockAlert() throws IOException;

    public List<Order> dashboardRecentOrders() throws IOException;

    public List<User> dashboardNewUsers() throws IOException;

    public Map<String,String> paymentStatics() throws IOException;
}
