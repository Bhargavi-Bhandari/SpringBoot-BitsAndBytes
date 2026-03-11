package com.bitsnbytes.product.dto;

import com.bitsnbytes.product.entity.Product;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CategoryDTO {

    private Long id;
    private String name;
    private List<ProductDTO> products;
}
