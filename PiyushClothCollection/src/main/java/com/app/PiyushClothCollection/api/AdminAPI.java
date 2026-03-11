package com.app.PiyushClothCollection.api;

import com.app.PiyushClothCollection.dto.OrderDTO;
import com.app.PiyushClothCollection.entity.Order;
import com.app.PiyushClothCollection.entity.User;
import com.app.PiyushClothCollection.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/admin")
public class AdminAPI {

    @Autowired
    private AdminService adminService;

    // Dashboard Overview:
    // - Statistics (Total sales, Total Orders, Total Customers, Revenue etc.)
    // - Sales (Weekly, Monthly, Yearly)
    // - Low Stock Products
    // - Recent Orders
    // - New Users

    @GetMapping("/dashboard/statistics")
     public ResponseEntity<Map<String,String>> dashboardStatistics() throws IOException {
         Map<String,String> statistics = adminService.dashboardStatistics();
        return new ResponseEntity<>(statistics, HttpStatus.OK);
     }

    @GetMapping("/dashboard/sales/{year}")
    public ResponseEntity<Map<String,String>> dashboardSales( @PathVariable String year) throws IOException {
        Map<String,String> sales = adminService.dashboardSales(year);
        return new ResponseEntity<>(sales, HttpStatus.OK);
    }

    @GetMapping("/dashboard/stock-alert")
    public ResponseEntity<Map<String,String>> dashboardStockAlert() throws IOException {
        Map<String,String> stockAlert = adminService.dashboardStockAlert();
        return new ResponseEntity<>(stockAlert, HttpStatus.OK);
    }

    @GetMapping("/dashboard/recent-orders")
    public ResponseEntity<List<Order>> dashboardRecentOrders() throws IOException {
        List<Order> recentsOrders = adminService.dashboardRecentOrders();
        return new ResponseEntity<>(recentsOrders, HttpStatus.OK);
    }

    @GetMapping("/dashboard/new-users")
    public ResponseEntity<List<User>> dashboardNewUsers() throws IOException {
        List<User> newUsers = adminService.dashboardNewUsers();
        return new ResponseEntity<>(newUsers, HttpStatus.OK);
    }

//    Dashboard API Ends


//      Admin : Products Management
//    - Add Product
//    - Update Product
//    - Delete Product

//    Already implemented in ProductAPI, so no need to repeat here.


    // Admin : Orders Management


    // Admin : Users Management
    // - View All Users

//    Already Implemented in UserAPI, so no need to repeat here.

    // Admin : Payment Management
    @GetMapping("/dashboard/payment-statics")
    public ResponseEntity<Map<String,String>> paymentStatics() throws IOException {
        Map<String,String> paymentStatics = adminService.paymentStatics();
        return new ResponseEntity<>(paymentStatics, HttpStatus.OK);
    }



}
