package com.example.marketplace.controller;
import com.example.marketplace.model.*;
import com.example.marketplace.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AdminViewController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrdersRepository ordersRepository;

    @GetMapping("/admin")
    public String dashboard(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "adminview";
    }

    @GetMapping("/admin/orders")
    public String get_all_orders(Model model) {
        List<Orders> all_orders = ordersRepository.findAll();
        List<OrdersDTO> order_data = new ArrayList<>();

        for (Orders o : all_orders) {
            Product p = productRepository.findById(o.getProductId());

            String description = (p.getSex() + " | " + p.getAge() + " years");

            order_data.add(new OrdersDTO(o.getId(), p.getName(), description, o.getQuantity(), o.getPrice(), o.getStatus()));
        }

        model.addAttribute("ordersItems", order_data);
        return "adminorders";
    }

    @PostMapping("/admin/orders/updateStatus")
    public String update_orders_status(@RequestParam int orderId, @RequestParam String new_status) {

        Orders order = ordersRepository.findById((long) orderId).orElse(null);
        if (order != null) {
            order.setStatus(new_status);
            ordersRepository.save(order);
        }
        return "redirect:/admin/orders";
    }

    @PostMapping("/admin/addproduct")
    public String addProduct(@ModelAttribute Product product) {
        System.out.println("Image Path received: " + product.getImagePath());
        productRepository.save(product);
        return "redirect:/admin";
    }

    @PostMapping("/admin/hide")
    public String hide(@RequestParam int productId) {
        Product p = productRepository.findById(productId);
        p.setHidden(!p.isHidden());
        productRepository.save(p);
        return "redirect:/admin";
    }

    @GetMapping("/admin/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Product product = productRepository.findById(id);
        model.addAttribute("product", product);
        return "editproduct";
    }

    @PostMapping("/admin/update")
    public String updateProduct(@ModelAttribute Product product) {
        productRepository.save(product);
        return "redirect:/admin";
    }
}
