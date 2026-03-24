package com.example.shopping.controller;

import com.example.shopping.model.CartItem;
import com.example.shopping.model.Product;
import com.example.shopping.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final ProductService productService;

    public CartController(ProductService productService) {
        this.productService = productService;
    }

    // Lấy giỏ hàng từ session
    private List<CartItem> getCart(HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    // Xem giỏ hàng
    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        List<CartItem> cart = getCart(session);
        double total = cart.stream().mapToDouble(CartItem::getTotal).sum();
        model.addAttribute("cart", cart);
        model.addAttribute("total", total);
        return "cart/cart";
    }

    // Thêm vào giỏ hàng
    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable int id,
                            @RequestParam(defaultValue = "1") int quantity,
                            HttpSession session) {
        List<CartItem> cart = getCart(session);
        Product product = productService.findById(id).orElse(null);
        if (product == null) return "redirect:/products";

        // Kiểm tra sản phẩm đã có trong giỏ chưa
        for (CartItem item : cart) {
            if (item.getProduct().getId() == id) {
                item.setQuantity(item.getQuantity() + quantity);
                return "redirect:/cart";
            }
        }
        cart.add(new CartItem(product, quantity));
        return "redirect:/cart";
    }

    // Cập nhật số lượng
    @PostMapping("/update/{id}")
    public String updateCart(@PathVariable int id,
                             @RequestParam int quantity,
                             HttpSession session) {
        List<CartItem> cart = getCart(session);
        for (CartItem item : cart) {
            if (item.getProduct().getId() == id) {
                if (quantity <= 0) {
                    cart.remove(item);
                } else {
                    item.setQuantity(quantity);
                }
                break;
            }
        }
        return "redirect:/cart";
    }

    // Xóa sản phẩm khỏi giỏ
    @PostMapping("/remove/{id}")
    public String removeFromCart(@PathVariable int id, HttpSession session) {
        List<CartItem> cart = getCart(session);
        cart.removeIf(item -> item.getProduct().getId() == id);
        return "redirect:/cart";
    }

    // Xóa toàn bộ giỏ hàng
    @PostMapping("/clear")
    public String clearCart(HttpSession session) {
        session.removeAttribute("cart");
        return "redirect:/cart";
    }
}