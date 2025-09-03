package com.BootCampAPI.MiniShopping.domain.service.impl;

import com.BootCampAPI.MiniShopping.domain.dao.OrderDao;
import com.BootCampAPI.MiniShopping.domain.dao.OrderItemDao;
import com.BootCampAPI.MiniShopping.domain.dao.ProductDao;
import com.BootCampAPI.MiniShopping.domain.dao.UserDao;
import com.BootCampAPI.MiniShopping.domain.dto.OrderDto;
import com.BootCampAPI.MiniShopping.domain.dto.OrderItemDto;
import com.BootCampAPI.MiniShopping.domain.entity.*;
import com.BootCampAPI.MiniShopping.domain.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;


import java.math.BigDecimal;
import java.util.List;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderDao orderDao;
    private final OrderItemDao orderItemDao;
    private final UserDao userDao;
    private final ProductDao productDao;
    private final ModelMapper mapper;

    @Transactional
    @Override
    public OrderDto createOrder(OrderDto dto, String username) {
        User user = userDao.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemDto itemDto : dto.getItems()) {
            Product product = productDao.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStock() < itemDto.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            product.setStock(product.getStock() - itemDto.getQuantity());
            productDao.save(product);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemDto.getQuantity());

            BigDecimal itemPrice = product.getPrice().multiply(BigDecimal.valueOf(itemDto.getQuantity()));
            item.setPrice(itemPrice);

            order.getItems().add(item);
            total = total.add(itemPrice);
        }

        order.setTotalAmount(total);

        Order savedOrder = orderDao.save(order);
        return mapper.map(savedOrder, OrderDto.class);
    }

    @Override
    public List<OrderDto> getUserOrders(String username) {
        User user = userDao.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderDao.findAll().stream()
                .filter(o -> o.getUser().getId().equals(user.getId()))
                .map(o -> mapper.map(o, OrderDto.class))
                .toList();
    }

    @Override
    public List<OrderDto> getAllOrders() {
        return orderDao.findAll().stream()
                .map(o -> mapper.map(o, OrderDto.class))
                .toList();
    }
}
