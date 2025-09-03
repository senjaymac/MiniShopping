package com.BootCampAPI.MiniShopping.domain.dao;

import com.BootCampAPI.MiniShopping.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderDao extends JpaRepository<Order,Long> {
}
