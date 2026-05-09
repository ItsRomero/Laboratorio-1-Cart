package gt.edu.guys.cart.repository;

import gt.edu.guys.cart.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}