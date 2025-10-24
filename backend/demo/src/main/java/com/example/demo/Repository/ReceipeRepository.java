package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Receipe;


@Repository
public interface ReceipeRepository extends JpaRepository<Receipe,Integer>,JpaSpecificationExecutor<Receipe>{
    
}
