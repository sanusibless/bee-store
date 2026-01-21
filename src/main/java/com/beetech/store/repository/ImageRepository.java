package com.beetech.store.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.beetech.store.model.Image;

public interface ImageRepository extends JpaRepository<Image, Long> {
    List<Image> findByProduct_Id(Long productId);
}
