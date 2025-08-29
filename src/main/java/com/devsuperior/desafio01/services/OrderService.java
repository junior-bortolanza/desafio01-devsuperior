package com.devsuperior.desafio01.services;

import com.devsuperior.desafio01.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private ShippingService shippingService;

    public OrderService() {}

    public double total(Order order, ShippingService shippingService) {
        double discount = order.getBasic() * (order.getDiscount() / 100);

        return (order.getBasic() - discount) + shippingService.shipment(order);
    }
}
