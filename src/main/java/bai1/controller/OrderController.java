package bai1.controller;

import bai1.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController   // = @Controller + @ResponseBody
@RequestMapping("/bai1/orders")
public class OrderController {

    private final OrderService orderService;

    // Constructor Injection
    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // GET all
    @GetMapping
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    // GET by id
    @GetMapping("/{id}")
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // POST (demo thêm mới)
    @PostMapping
    public String createOrder() {
        return "Tao don hang moi thanh cong!";
    }
}