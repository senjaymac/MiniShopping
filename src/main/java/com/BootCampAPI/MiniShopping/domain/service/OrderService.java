package com.BootCampAPI.MiniShopping.domain.service;

import com.BootCampAPI.MiniShopping.domain.dto.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(OrderDto dto, String username);
    List<OrderDto> getUserOrders(String username);
    List<OrderDto> getAllOrders();
}
