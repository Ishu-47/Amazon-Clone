package com.ishu.Amazon.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.*;

@Data
@AllArgsConstructor
public class CartResponse {
    private List<CartItemDTO> items;
    private Double totalOrderPrice;
}


