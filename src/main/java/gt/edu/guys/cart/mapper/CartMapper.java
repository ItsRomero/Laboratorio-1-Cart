import gt.edu.guys.cart.dto.CartDTO;
import gt.edu.guys.cart.dto.CartItemDTO;
import gt.edu.guys.cart.entity.Cart;
import gt.edu.guys.cart.entity.CartItem;

public class CartMapper {

    public static CartDTO toDTO(Cart cart) {
        CartDTO dto = new CartDTO();
        dto.setCartId(cart.getId());
        dto.setStatus(cart.getStatus());

        dto.setItems(
                cart.getItems().stream()
                        .map(CartMapper::toItemDTO)
                        .toList()
        );

        return dto;
    }

    public static CartItemDTO toItemDTO(CartItem item) {
        CartItemDTO dto = new CartItemDTO();
        dto.setProductId(item.getProduct().getId());
        dto.setProductName(item.getProduct().getName());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());
        return dto;
    }
}