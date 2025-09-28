package com.spring.task5.jarepo;

import com.spring.task5.Model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Todorepo extends JpaRepository<Todo,Integer> {
}

