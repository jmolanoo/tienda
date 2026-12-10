package com.tiendaladona.tienda.services;

import com.tiendaladona.tienda.models.*;
import com.tiendaladona.tienda.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public void addToCart(String userEmail, ProductVariant variant, int quantity) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();

        Cart cart = cartRepository.findByUser(user).orElseGet(() -> {
            Cart c = new Cart();
            c.setUser(user);
            return cartRepository.save(c);
        });

        CartItem existingItem = cart.getItems().stream()
                .filter(i -> i.getProductVariant().getId().equals(variant.getId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            cartItemRepository.save(existingItem);
        } else {
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .productVariant(variant)
                    .quantity(quantity)
                    .unitPrice(variant.getOfferPrice() != null ? variant.getOfferPrice() : variant.getPrice())
                    .build();
            cartItemRepository.save(newItem);
        }
    }

    @Transactional
    public void createOrder(List<Long> cartItemIds, String address, String paymentMethod) {
        List<CartItem> items = cartItemRepository.findAllById(cartItemIds);
        User user = items.get(0).getCart().getUser();
        Order order = Order.builder()
                .user(user)
                .date(java.time.LocalDateTime.now())
                .status(Order.OrderStatus.PENDING)
                .address(address)
                .paymentMethod(paymentMethod)
                .total(items.stream().mapToDouble(CartItem::getSubtotal).sum())
                .build();
        
        orderRepository.save(order);

        for (CartItem item : items) {
            OrderDetail detail = OrderDetail.builder()
                    .order(order)
                    .productVariant(item.getProductVariant())
                    .amount(item.getQuantity())
                    .unitPrice(item.getUnitPrice())
                    .subtotal(item.getSubtotal())
                        .build();
            
            orderDetailRepository.save(detail);
        }

        for (CartItem item : items) {
            ProductVariant variant = item.getProductVariant();
            int updatedStock = (variant.getStock() == null ? 0 : variant.getStock()) - item.getQuantity();
            variant.setStock(updatedStock);
        }

        cartItemRepository.deleteAllById(cartItemIds);
    }

}