package com.codewithme.www.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codewithme.www.model.Custumer;

@Repository
public interface CustumerRepository extends JpaRepository<Custumer,Integer>{

}
