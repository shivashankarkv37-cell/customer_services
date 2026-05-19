package com.codewithme.www.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codewithme.www.Repo.CustumerRepository;
import com.codewithme.www.model.Custumer;

@Service
public class CustumerServices {

	@Autowired
	CustumerRepository custumerRepository;
	public Custumer addCustumer(Custumer custumer) {
		return custumerRepository.save(custumer);
	}
	public List<Custumer> getAllCustumer() {
		return custumerRepository.findAll();
	}
	public Custumer getCustumerById(int custId) {
		return custumerRepository.findById(custId).get();
	}
}
