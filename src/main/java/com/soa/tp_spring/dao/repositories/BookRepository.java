package com.soa.tp_spring.dao.repositories;

import com.soa.tp_spring.dao.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookRepository extends JpaRepository<Book, Integer> {
}
