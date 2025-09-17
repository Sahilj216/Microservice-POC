package com.ttn.orderservice.dto;

import com.ttn.orderservice.entities.Orders;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

/**
 * DTO for {@link com.ttn.orderservice.entities.Orders}
 */
@AllArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderDto {
    final UUID productId;
    final Integer quantity;
    final Double totalPrice;
}