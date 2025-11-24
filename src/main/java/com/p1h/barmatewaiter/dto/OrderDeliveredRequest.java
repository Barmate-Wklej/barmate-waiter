package com.p1h.barmatewaiter.dto;

import lombok.Data;

@Data
public class OrderDeliveredRequest {
    private String orderId;
    private Integer seatId;
}
