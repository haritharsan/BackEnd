package com.example.demo.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.LoginDto;
import com.example.demo.Model.LoginModel;

import com.example.demo.service.LoginService;

@CrossOrigin()
@RestController
public class LoginController {

	@Autowired
	public LoginService loginService;
	
	@PostMapping("/post")
	public LoginModel saveDonor(@RequestBody LoginDto loginDto) {
		return loginService.createLogin(loginDto);
	}
	
	@GetMapping("/getAll")
	public List<LoginModel> findAll() {
		return loginService.getAll();
	}
	@DeleteMapping("/delete/{id}")
	public void deleteData(@PathVariable Long id) {
		 loginService.deleteUser(id);
		
	}

	@PutMapping("/update/{id}")
	public LoginModel updateUser(@PathVariable Long id, @RequestBody LoginDto loginDto) {
		return loginService.updateData(id,loginDto);
	}
}
