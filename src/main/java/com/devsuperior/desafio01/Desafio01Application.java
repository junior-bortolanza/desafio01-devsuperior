package com.devsuperior.desafio01;

import com.devsuperior.desafio01.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import com.devsuperior.desafio01.services.OrderService;
import com.devsuperior.desafio01.services.ShippingService;

@SpringBootApplication
@ComponentScan({"com.devsuperior"})
public class Desafio01Application implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

    @Autowired
    private ShippingService shippingService;

	public static void main(String[] args) {

        SpringApplication.run(Desafio01Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Order order = new Order(1034, 150.0, 20.0);
        Order order1 = new Order(2282, 800.0, 10.0);
        Order order2 = new Order(1309, 95.90, 0.0);

        double resultado = orderService.total(order, shippingService);
        double resultado1 = orderService.total(order1, shippingService);
        double resultado2 = orderService.total(order2, shippingService);


        System.out.println("Pedido código " + order.getCode());
        System.out.printf("Valor total: R$ %.2f%n", resultado);
        System.out.println();
        System.out.println("Pedido código " + order1.getCode());
        System.out.printf("Valor total: R$ %.2f%n", resultado1);
        System.out.println();
        System.out.println("Pedido código " + order2.getCode());
        System.out.printf("Valor total: R$ %.2f%n", resultado2);
    }
}
