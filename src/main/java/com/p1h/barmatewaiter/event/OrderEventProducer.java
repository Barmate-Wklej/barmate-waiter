package com.p1h.barmatewaiter.event;

import com.p1h.barmate.OrderDelivered;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducer {
    private final KafkaTemplate<String, OrderDelivered> kafkaTemplate;
    @Value("${spring.kafka.producer.topic}")
    private String TOPIC;

    public void sendOrderDeliveredEvent(OrderDelivered orderDelivered) {
        try {
            var record = new ProducerRecord<>(TOPIC, orderDelivered.getOrderId(), orderDelivered);
            kafkaTemplate.send(record);
            log.info("Sent order DELIVERED to Kafka: " + orderDelivered);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message", e);
        }
    }
}
