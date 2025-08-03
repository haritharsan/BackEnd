package com.example.demo.RepositoryInt;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.LoginModel;

@Repository
public interface LoginRepositoryInt extends JpaRepository<LoginModel, Long>{

}
