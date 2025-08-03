package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.LoginDto;

import com.example.demo.Model.LoginModel;
import com.example.demo.RepositoryInt.LoginRepositoryInt;



@Service
public class LoginService {
	
	@Autowired
	public LoginRepositoryInt loginRepositoryInt;
	
	public LoginModel createLogin(LoginDto loginDto) {
		LoginModel login = new LoginModel();
	    login.setUserName(loginDto.getUserName());
	    login.setAge(loginDto.getAge());
	    login.setGender(loginDto.getGender());
	    login.setNumber(loginDto.getNumber());
	    login.setEmail(loginDto.getEmail());
		return loginRepositoryInt.save(login);
		
	}
	
	
	public List<LoginModel> getAll() {
		return loginRepositoryInt.findAll();
		}
	
	public void deleteUser(Long id) {
		loginRepositoryInt.deleteById(id);
	}
	
	   public LoginModel updateData(Long id, LoginDto loginDto) {
	    	LoginModel update= loginRepositoryInt.findById(id).get();
	        update.setUserName(loginDto.getUserName());
		    update.setAge(loginDto.getAge());
		    update.setGender(loginDto.getGender());
		    update.setNumber(loginDto.getNumber());
		    update.setEmail(loginDto.getEmail());
	    	return loginRepositoryInt.save(update);
	    }
	

}
