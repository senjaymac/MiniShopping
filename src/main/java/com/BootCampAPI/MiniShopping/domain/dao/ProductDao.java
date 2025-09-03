package com.BootCampAPI.MiniShopping.domain.dao;

import com.BootCampAPI.MiniShopping.domain.entity.Product;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ProductDao extends JpaRepository<Product,Long>{
}
