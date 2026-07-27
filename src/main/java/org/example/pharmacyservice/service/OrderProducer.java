package org.example.pharmacyservice.service;



import lombok.RequiredArgsConstructor;
import org.example.pharmacyservice.event.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class OrderProducer {


    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;


    private static final String TOPIC = "medicine-stock-events";


    public void sendOrder(OrderEvent event){

        kafkaTemplate.send(
                TOPIC,
                event.getMedicineId(),
                event
        );

    }
}