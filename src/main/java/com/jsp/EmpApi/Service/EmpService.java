package com.jsp.EmpApi.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import com.jsp.EmpApi.Entity.EmpTabel;
import com.jsp.EmpApi.Exception.DataExistException;
import com.jsp.EmpApi.Exception.DataNotFoundException;
import com.jsp.EmpApi.Repositary.EmpRepositary;

@Service
public class EmpService {
   
	@Autowired
	private EmpRepositary er;

	public List<EmpTabel> getrecords(int page, int size, String sort, boolean desc) {
		PageRequest pageRequest = PageRequest.of(page-1, size, desc? Sort.by(sort).descending():Sort.by(sort));
		List<EmpTabel> e1=	er.findAll(pageRequest).getContent();
		if(e1.isEmpty()) {
			throw new  DataNotFoundException("No records found in the data base");
		}
		return e1 ;  
	}

	public EmpTabel saverecord(EmpTabel e1) {
	if(er.existsByPhone(e1.getPhone()))
		throw new DataExistException("The data  with This Phone number is alredy present");
		return er.save(e1);
	}

	public EmpTabel getDataById( Integer id) {
	 return  er.findById(id)
			 .orElseThrow(()->new DataNotFoundException("No record found with the id:"+id));
	}

	public List<EmpTabel> findbyName(String name) {
		List<EmpTabel> e1=	er.findByName(name);
		if(e1.isEmpty()) {
			throw new  DataNotFoundException("No records found in the data base with name:"+name);
		}
		return e1 ; 
	}

	public EmpTabel findbyPhone(long phone) {	
		 return  er.findByPhone(phone)
				 .orElseThrow(()->new DataNotFoundException("No record found with the phone:"+phone));
	}

	public List<EmpTabel> findbyDept(String dept) {
		List<EmpTabel> e1=	er.findByDepartment(dept);
		if(e1.isEmpty()) {
			throw new  DataNotFoundException("No records found in the data base with name:"+dept);
		}
		return e1 ; 
	}

	public void deletebyid(Integer id) {
		 er.findById(id)
		 .orElseThrow(()->new DataNotFoundException("No record found with the id:"+id));
		er.deleteById(id);
		
	}

	public EmpTabel updatefull(Integer id, EmpTabel e2) {
		 er.findById(id)
		 .orElseThrow(()->new DataNotFoundException("No record found with the id:"+id));
		 e2.setId(id);
		return er.save(e2);
	}

	public EmpTabel partialupdate(Integer id, EmpTabel e2) {
		 EmpTabel e1= er.findById(id)
		 .orElseThrow(()->new DataNotFoundException("No record found with the id:"+id));
		 if(e2.getDepartment()!=null) {
			 e1.setDepartment(e2.getDepartment());
		 }
		 if(e2.getName()!=null) {
			 e1.setName(e2.getName());
		 }
		 if(e2.getSalary()!=null) {
			 e1.setSalary(e2.getSalary());
		 }
		 if(e2.getPhone()!=0) {
			 e1.setPhone(e2.getPhone());
		 }
		return er.save(e1);
	}



}

