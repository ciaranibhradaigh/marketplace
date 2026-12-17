package com.example.marketplace.controller;
import com.example.marketplace.model.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.marketplace.repository.*;
import org.springframework.stereotype.Controller;
import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UserViewController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrdersRepository ordersRepository;

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "userview";
    }

    @GetMapping("/home/cart")
    public String cart(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        List<Cart> cartItems = cartRepository.findByUserId(user.getId());

        List<CartDTO> displayItems = new ArrayList<>();
        int grandTotal = 0;

        for (Cart item : cartItems) {
            Product p = productRepository.findById(item.getProductId());
            int subtotal = p.getPrice() * item.getQuantity();
            displayItems.add(new CartDTO(p.getID(), p.getName(), p.getPrice(), item.getQuantity(), subtotal));
            grandTotal += subtotal;
        }

        model.addAttribute("cartItems", displayItems);
        model.addAttribute("grandTotal", grandTotal);

        return "usercart";
    }

    @PostMapping("/home/cart/update")
    public String updateCartQuantity(@RequestParam int productId, @RequestParam int quantity, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        Cart item = cartRepository.findByUserIdAndProductId(user.getId(), productId);
        if (item != null) {
            if (quantity > 0) {
                item.setQuantity(quantity);
                cartRepository.save(item);
            } else {
                cartRepository.delete(item);
            }
        }
        return "redirect:/home/cart";
    }

    @PostMapping("/home/cart/remove")
    public String removeProduct(@RequestParam int productId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        Cart item = cartRepository.findByUserIdAndProductId(user.getId(), productId);
        if (item != null) {
            cartRepository.delete(item);
        }
        return "redirect:/home/cart";
    }

    @GetMapping("/home/orders")
    public String userorders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        List<Orders> ordersItems = ordersRepository.findByUserId(user.getId());

        List<OrdersDTO> orderDisplay = new ArrayList<>();

        for (Orders item : ordersItems) {
            Product p = productRepository.findById(item.getProductId());

            String description = p.getAge() + " years old, " + p.getSex();

            orderDisplay.add(new OrdersDTO(item.getId(), p.getName(), description, item.getQuantity(), item.getPrice(), item.getStatus()));
        }

        model.addAttribute("ordersItems", orderDisplay);

        return "userorders";
    }

    @GetMapping("/home/cat/{id}")
    public String catDetails(@PathVariable int id) {
        return "cat" + id;
    }

    @PostMapping("/home/add-to-cart")
    public String addToCart(@RequestParam int productId, HttpSession session, @RequestParam int quantity) {

        User user = (User) session.getAttribute("user");
        int userId = user.getId();

        Cart itemExists = cartRepository.findByUserIdAndProductId(userId, productId);
        if ( itemExists != null) {
            itemExists.setQuantity(itemExists.getQuantity() + quantity);
            cartRepository.save(itemExists);
        } else {
            Cart item = new Cart(userId, productId, quantity);
            cartRepository.save(item);
        }
        return "redirect:/home";
    }

    @PostMapping("/home/cart/purchased")
    @Transactional
    public String purchased(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        int userId = user.getId();

        List<Cart> itemsInCart = cartRepository.findByUserId(userId);

        for (Cart item : itemsInCart) {
            Product p = productRepository.findById(item.getProductId());

            Orders history = new Orders(userId, p.getID(), item.getQuantity(), p.getPrice());
            ordersRepository.save(history);
        }

        cartRepository.deleteByUserId(userId);

        return "purchased";
    }
}