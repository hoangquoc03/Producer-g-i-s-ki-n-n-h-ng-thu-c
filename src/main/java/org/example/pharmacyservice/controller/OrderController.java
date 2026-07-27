package org.example.pharmacyservice.controller;




import lombok.RequiredArgsConstructor;


import org.example.pharmacyservice.event.OrderEvent;
import org.example.pharmacyservice.service.OrderProducer;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {


    private final OrderProducer producer;



    @PostMapping("/checkout")
    public String checkout(
            @RequestBody OrderEvent event
    ){


        event.setTimestamp(
                System.currentTimeMillis()
        );


        producer.sendOrder(event);


        return "Thanh toán thành công";


    }

}