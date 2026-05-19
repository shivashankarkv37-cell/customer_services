package com.codewithme.www.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewithme.www.Repo.CustumerRepository;
import com.codewithme.www.model.Custumer;

@RestController
@RequestMapping("/custumer")
public class CustumerController {
	@Autowired
	CustumerRepository custumerServices;
	
	@PostMapping("/add")
	public Custumer addCustumer(@RequestBody Custumer custumer) {
		return custumerServices.save(custumer);
	}
	@GetMapping("/fetch")
	public List<Custumer> getAllCustumer() {
		return custumerServices.findAll();
	}
	@GetMapping("/fetch/{custId}")
	public Custumer getCustumerById(@PathVariable int custId) {
		return custumerServices.findById(custId).get();
	}
}
