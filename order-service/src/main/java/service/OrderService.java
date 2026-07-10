package com.api.orderservice.service;

import com.api.orderservice.dto.OrderDto;
import com.api.orderservice.entity.Order;
import com.api.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderDto createOrder(OrderDto orderDto) {

        Order order = new Order();
        order.setProductName(orderDto.getProductName());
        order.setPrice(orderDto.getPrice());
        order.setCustomerId(orderDto.getCustomerId());

        Order savedOrder = orderRepository.save(order);

        RestTemplate restTemplate = new RestTemplate();

        Object customerDetails = restTemplate.getForObject(
                "http://localhost:8081/customers/" + savedOrder.getCustomerId(),
                Object.class
        );

        return new OrderDto(
                savedOrder.getId(),
                savedOrder.getProductName(),
                savedOrder.getPrice(),
                savedOrder.getCustomerId(),
                customerDetails
        );
    }

    public OrderDto getOrderById(Integer id) {

        Order order = orderRepository.findById(id).orElse(null);

        if (order == null) {
            return null;
        }

        RestTemplate restTemplate = new RestTemplate();

        Object customerDetails = restTemplate.getForObject(
                "http://localhost:8081/customers/" + order.getCustomerId(),
                Object.class
        );

        return new OrderDto(
                order.getId(),
                order.getProductName(),
                order.getPrice(),
                order.getCustomerId(),
                customerDetails
        );
    }
}