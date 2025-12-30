package com.tamayoshi.devsuperior.desafio01;


import com.tamayoshi.devsuperior.desafio01.entities.Order;
import com.tamayoshi.devsuperior.desafio01.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Desafio01Application implements CommandLineRunner {

	@Autowired
	OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(Desafio01Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Order order1 = new Order(150.00, 1034 , 20.0);
		System.out.println("Pedido código " + order1.getCode());
		System.out.printf("Valor total: R$%.2f%n%n", orderService.total(order1));

		Order order2 = new Order(800.00, 2282 , 10.0);
		System.out.println("Pedido código " + order2.getCode());
		System.out.printf("Valor total: R$%.2f%n%n", orderService.total(order2));

		Order order3 = new Order(95.90, 1309 , 0.0);
		System.out.println("Pedido código " + order3.getCode());
		System.out.printf("Valor total: R$%.2f%n", orderService.total(order3));
	}
}
