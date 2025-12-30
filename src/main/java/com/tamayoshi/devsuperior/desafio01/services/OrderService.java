package com.tamayoshi.devsuperior.desafio01.services;

import com.tamayoshi.devsuperior.desafio01.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;

    public double total(Order order){

        double descount = order.getBasic() * order.getDiscount() / 100;

        double shippmentFee = shippingService.shippment(order);

        double result = order.getBasic() - descount + shippmentFee;

        return result;

    }
}
