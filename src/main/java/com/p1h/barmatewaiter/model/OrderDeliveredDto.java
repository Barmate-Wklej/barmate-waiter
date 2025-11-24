package com.p1h.barmatewaiter.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderDeliveredDto {
    private String orderId;
    private Integer seatId;
    @Builder.Default
    private OrderStatus orderStatus = OrderStatus.DELIVERED;
}
