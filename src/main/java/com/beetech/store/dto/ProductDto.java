
package com.beetech.store.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

import com.beetech.store.model.Category;

@Data
public class ProductDto {
    private Long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int inventory;
    private String description;
    private Category category;
    private List<ImageDto> images;
}
