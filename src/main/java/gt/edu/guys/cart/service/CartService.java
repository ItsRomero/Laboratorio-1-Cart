package gt.edu.guys.cart.service;

import gt.edu.guys.cart.entity.*;
import gt.edu.guys.cart.exception.CartNotFoundException;
import gt.edu.guys.cart.exception.ProductNotFoundException;
import gt.edu.guys.cart.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private CartItemRepository itemRepo;

    public Cart createCart() {
        return cartRepo.save(new Cart());
    }

    public Cart addProduct(Long cartId, Long productId, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }

        Cart cart = cartRepo.findById(cartId)
                .orElseThrow(() -> new CartNotFoundException("Carrito no encontrado"));

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Producto no encontrado"));

        if (cart.getItems() == null) {
            cart.setItems(new ArrayList<>());
        }

        CartItem existingItem = findItem(cart, productId);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            itemRepo.save(existingItem);
            return cartRepo.save(cart);
        }

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setPrice(product.getPrice());

        cart.getItems().add(item);

        itemRepo.save(item);
        return cartRepo.save(cart);
    }

    public Cart removeProduct(Long cartId, Long productId) {

        Cart cart = cartRepo.findById(cartId)
                .orElseThrow(() -> new CartNotFoundException("Carrito no encontrado"));

        CartItem itemToRemove = findItem(cart, productId);

        if (itemToRemove != null) {
            cart.getItems().remove(itemToRemove);
            itemRepo.delete(itemToRemove);
        }

        return cartRepo.save(cart);
    }

    public double getTotal(Long cartId) {

        Cart cart = cartRepo.findById(cartId)
                .orElseThrow(() -> new CartNotFoundException("Carrito no encontrado"));

        if (cart.getItems() == null) {
            return 0.0;
        }

        return cart.getItems().stream()
                .mapToDouble(item ->
                        item.getPrice() * item.getQuantity()
                )
                .sum();
    }

    private CartItem findItem(Cart cart, Long productId) {

        if (cart.getItems() == null) return null;

        return cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElse(null);
    }
}