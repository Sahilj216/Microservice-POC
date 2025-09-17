package com.ttn.orderservice.controller;

import com.ttn.orderservice.dto.OrderDto;
import com.ttn.orderservice.dto.ProductDTO;
import com.ttn.orderservice.entities.Orders;
import com.ttn.orderservice.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;

    @GetMapping("/order")
    public ResponseEntity<List<Orders>> getAllOrder() {
        return ResponseEntity.ok(orderRepository.findAll());
    }

    @GetMapping("/order/{id}")
    public ResponseEntity<List<Orders>> getOrdersForProduct(@PathVariable String id) {
       return ResponseEntity.ok(orderRepository.findByProductId(UUID.fromString(id)));
    }

    @PostMapping("/order")
    public ResponseEntity<String> createOrder(@RequestBody OrderDto orderDto) {
        ProductDTO productDTO = restTemplate.getForObject(
                "http://PRODUCT-SERVICE/api/product/" + orderDto.getProductId(),
                ProductDTO.class
        );
        Double totalPrice = productDTO.getPrice() * orderDto.getQuantity();
        Orders orders = new Orders();
        orders.setProductId(orderDto.getProductId());
        orders.setQuantity(orderDto.getQuantity());
        orders.setTotalPrice(totalPrice);
        orderRepository.save(orders);
        return ResponseEntity.ok(orders.getId().toString());
    }


}
