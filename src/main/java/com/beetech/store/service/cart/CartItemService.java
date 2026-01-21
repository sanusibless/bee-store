package com.beetech.store.service.cart;

import com.beetech.store.exceptions.ResourceNotFoundException;
import com.beetech.store.model.Cart;
import com.beetech.store.model.CartItem;
import com.beetech.store.model.Product;
import com.beetech.store.repository.CartItemRepository;
import com.beetech.store.repository.CartRepository;
import com.beetech.store.service.product.IProductService;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartItemService implements ICartItemService {
  private final CartItemRepository cartItemRepository;
  private final CartRepository cartRepository;
  private final IProductService productService;
  private final ICartService cartService;

  @Override
  public void addItemToCart(Long cartId, Long productId, int quantity) {
    // 1. Get the cart
    // 2. Get the product
    // 3. check if the product already in the cart
    //4. if yes, then increase the quantity with the requested quantity
    //5. If No, the initiate new CartItem entry
    Cart cart = cartService.getCart(cartId);
    Product product = productService.getProductById(productId);
    CartItem cartItem = cart.getItems().stream()
        .filter(item -> item.getProduct().getId().equals(productId)).
        findFirst().orElse(new CartItem());
    if(cartItem.getId() == null) {
        cartItem.setCart(cart);
        cartItem.setProduct(product);
        cartItem.setQuantity(quantity);
        cartItem.setUnitPrice(product.getPrice());
    } else {
        cartItem.setQuantity(cartItem.getQuantity() + quantity);
    }

    cartItem.setTotalPrice();
    cart.addItem(cartItem);
    cartItemRepository.save(cartItem);
    cartRepository.save(cart);

  }

  @Override
  public void removeItemFromCart(Long cartId, Long productId) {
    Cart cart = cartService.getCart(cartId);
    CartItem itemToRemove = cart.getItems().stream()
        .filter(item -> item.getProduct().getId().equals(productId))
        .findFirst().orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    if(itemToRemove != null) {
        cart.removeItem(itemToRemove);
        cartRepository.delete(cart);
    }
  }

  @Override
  public void updateItemQuantity(Long cartId, Long productId, int quantity) {
    Cart cart = cartService.getCart(cartId);
    CartItem itemToUpdate = cart.getItems()
        .stream()
        .filter(item -> item.getProduct().getId().equals(productId))
        .findFirst()
        .map(item -> {
          item.setQuantity(quantity);
          item.setUnitPrice(item.getProduct().getPrice());
          item.setTotalPrice();
          return item;
        }).orElse(null);
    BigDecimal totalAmount = cart.getTotalAmount();
    cart.setTotalAmount(totalAmount); 
    cartRepository.save(cart);
  }
}
