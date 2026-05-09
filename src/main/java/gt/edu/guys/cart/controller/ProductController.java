package gt.edu.guys.cart.controller;

import gt.edu.guys.cart.entity.Product;
import gt.edu.guys.cart.service.ProductService;
import gt.edu.guys.cart.dto.ProductDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public Product create(@RequestBody ProductDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());

        return service.save(product);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.findAll();
    }
}