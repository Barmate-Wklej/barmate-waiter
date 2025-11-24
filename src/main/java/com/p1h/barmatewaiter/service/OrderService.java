package com.p1h.barmatewaiter.service;

import com.p1h.barmate.OrderDelivered;
import com.p1h.barmatewaiter.dto.OrderDeliveredRequest;
import com.p1h.barmatewaiter.event.OrderEventProducer;
import com.p1h.barmatewaiter.model.OrderDeliveredDto;
import com.p1h.barmatewaiter.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderEventProducer eventProducer;

    public OrderDeliveredDto process(OrderDeliveredRequest request) {
        var orderDelivered = OrderDelivered.newBuilder()
                .setOrderId(request.getOrderId())
                .setSeatId(request.getSeatId())
                .setOrderStatus(OrderStatus.DELIVERED.toString())
                .build();

        eventProducer.sendOrderDeliveredEvent(orderDelivered);

        var orderDeliveredDto = OrderDeliveredDto.builder()
                .orderId(request.getOrderId())
                .seatId(request.getSeatId())
                .orderStatus(OrderStatus.DELIVERED)
                .build();
        return orderDeliveredDto;
    }

}
