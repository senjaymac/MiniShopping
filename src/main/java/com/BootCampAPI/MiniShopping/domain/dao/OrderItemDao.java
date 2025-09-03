package com.BootCampAPI.MiniShopping.domain.dao;

import com.BootCampAPI.MiniShopping.domain.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemDao extends JpaRepository<OrderItem,Long> {
}
