package gt.edu.guys.cart.controller;

import gt.edu.guys.cart.entity.Cart;
import gt.edu.guys.cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService service;

    @PostMapping
    public Cart createCart() {
        return service.createCart();
    }

    @PostMapping("/{cartId}/add")
    public Cart addProduct(
            @PathVariable Long cartId,
            @RequestParam Long productId,
            @RequestParam int quantity) {

        return service.addProduct(cartId, productId, quantity);
    }

    @DeleteMapping("/{cartId}/remove")
    public Cart removeProduct(
            @PathVariable Long cartId,
            @RequestParam Long productId) {

        return service.removeProduct(cartId, productId);
    }

    @GetMapping("/{cartId}/total")
    public double getTotal(@PathVariable Long cartId) {
        return service.getTotal(cartId);
    }
}