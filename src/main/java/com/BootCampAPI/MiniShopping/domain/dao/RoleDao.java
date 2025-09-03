package com.BootCampAPI.MiniShopping.domain.dao;


import com.BootCampAPI.MiniShopping.domain.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleDao extends JpaRepository<Role,Long> {
    Optional<Role> findByRoleName(String roleName);
}
