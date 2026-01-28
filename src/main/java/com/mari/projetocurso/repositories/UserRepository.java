package com.mari.projetocurso.repositories;

import com.mari.projetocurso.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
