package com.tamayoshi.devsuperior.desafio01.services;

import com.tamayoshi.devsuperior.desafio01.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shippment(Order order){
        if(order.getBasic() < 100 && order.getBasic() > 0){
            return 20.0;
        }
        if(order.getBasic() >= 200){
            return 0.0;
        }else{
            return 12.0;
        }
    }
}
