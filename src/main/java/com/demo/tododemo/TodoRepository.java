package com.demo.tododemo;

import org.springframework.data.repository.CrudRepository;

public interface TodoRepository extends CrudRepository<Todo,String> {

}
