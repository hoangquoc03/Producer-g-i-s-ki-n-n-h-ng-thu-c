package org.example.pharmacyservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {


    private String orderId;


    private String medicineId;


    private Integer quantity;


    private Long timestamp;

}