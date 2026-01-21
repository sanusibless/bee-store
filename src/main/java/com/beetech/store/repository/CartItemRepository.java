package com.beetech.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.beetech.store.model.CartItem;


public interface CartItemRepository extends JpaRepository<CartItem, Long>{
    void deleteAllByCartId(Long id);
}
