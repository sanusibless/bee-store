package com.beetech.store.service.cart;

import java.math.BigDecimal;

import com.beetech.store.model.Cart;

public interface ICartService {
    Cart getCart(Long id);
    void clearCart(Long id);
    BigDecimal getTotalPrice(Long id);
}
