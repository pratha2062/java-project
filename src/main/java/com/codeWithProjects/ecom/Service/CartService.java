package com.codeWithProjects.ecom.Service;

import com.codeWithProjects.ecom.Model.CartItem;
import com.codeWithProjects.ecom.Model.Food;
import com.codeWithProjects.ecom.Model.User;
import com.codeWithProjects.ecom.repository.CartItemRepository;
import com.codeWithProjects.ecom.repository.FoodRepository;
import com.codeWithProjects.ecom.repository.UserRepository;
import com.codeWithProjects.ecom.dto.CartItemDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public CartItemDTO addToCart(Long foodId, Integer quantity) {
        User user = getCurrentUser();
        Food food = foodRepository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        // Check if item already in cart
        List<CartItem> existingItems = cartItemRepository.findByUser(user);
        CartItem cartItem = existingItems.stream()
                .filter(item -> item.getFood().getId().equals(foodId))
                .findFirst()
                .orElse(new CartItem());

        if (cartItem.getId() == null) {
            cartItem.setUser(user);
            cartItem.setFood(food);
            cartItem.setQuantity(quantity);
        } else {
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        }

        cartItem.setTotalPrice(food.getPrice() * cartItem.getQuantity());

        CartItem savedItem = cartItemRepository.save(cartItem);
        return convertToDTO(savedItem);
    }

    public List<CartItemDTO> getCartItems() {
        User user = getCurrentUser();
        return cartItemRepository.findByUser(user).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    @Transactional
    public void clearCart() {
        User user = getCurrentUser();
        cartItemRepository.deleteByUser(user);
    }

    public CartItemDTO updateQuantity(Long cartItemId, Integer quantity) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        cartItem.setQuantity(quantity);
        cartItem.setTotalPrice(cartItem.getFood().getPrice() * quantity);

        CartItem updatedItem = cartItemRepository.save(cartItem);
        return convertToDTO(updatedItem);
    }

    private CartItemDTO convertToDTO(CartItem cartItem) {
        CartItemDTO dto = new CartItemDTO();
        dto.setId(cartItem.getId());
        dto.setFoodId(cartItem.getFood().getId());
        dto.setFoodName(cartItem.getFood().getName());
        dto.setQuantity(cartItem.getQuantity());
        dto.setPrice(cartItem.getFood().getPrice());
        dto.setTotalPrice(cartItem.getTotalPrice());
        return dto;
    }
}