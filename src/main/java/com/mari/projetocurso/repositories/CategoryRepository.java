package com.mari.projetocurso.repositories;

import com.mari.projetocurso.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
