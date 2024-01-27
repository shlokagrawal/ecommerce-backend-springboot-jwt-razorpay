package com.shlok.ecommercebackendproject.request;

import com.shlok.ecommercebackendproject.model.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddItemRequest {
    private Long productId;
    private Integer quantity;
    private String size;
    private Integer price;
}
