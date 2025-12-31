package com.jsp.EmpApi.Repositary;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.EmpApi.Entity.EmpTabel;

public interface EmpRepositary extends JpaRepository<EmpTabel, Integer> {

	boolean existsByPhone(long phone);

	List<EmpTabel> findByName(String name);

	Optional<EmpTabel> findByPhone(long phone);

	List<EmpTabel> findByDepartment(String dept);


}
