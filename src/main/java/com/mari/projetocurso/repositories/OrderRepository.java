package com.mari.projetocurso.repositories;

import com.mari.projetocurso.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
