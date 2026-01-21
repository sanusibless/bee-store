package com.beetech.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.beetech.store.model.Cart;


public interface CartRepository extends JpaRepository<Cart, Long> {

}
