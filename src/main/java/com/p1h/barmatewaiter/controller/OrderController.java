package com.p1h.barmatewaiter.controller;

import com.p1h.barmatewaiter.dto.OrderDeliveredRequest;
import com.p1h.barmatewaiter.model.OrderDeliveredDto;
import com.p1h.barmatewaiter.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/waiter/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDeliveredDto> processOrder(@RequestBody OrderDeliveredRequest request) {
        var orderDelivered = orderService.process(request);
        return ResponseEntity.ok(orderDelivered);
    }
}
