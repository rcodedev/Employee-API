package com.jsp.EmpApi.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.EmpApi.Entity.EmpTabel;
import com.jsp.EmpApi.Service.EmpService;

@RestController
@RequestMapping("/api/v1/employees")
public class EmpController {
	
	@Autowired
    private EmpService es;
	
	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	public List<EmpTabel> getdata(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "id") String sort, @RequestParam(defaultValue = "false") boolean desc){
		return es.getrecords(page, size, sort, desc); 
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public EmpTabel save(@RequestBody EmpTabel e1) {
		return es.saverecord(e1);
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(HttpStatus.ACCEPTED)
	public EmpTabel getbyid( @PathVariable Integer id) {
		return es.getDataById(id);
	}
	
	@GetMapping("/name/{name}")
	@ResponseStatus(HttpStatus.OK)
	public List<EmpTabel> findbyname(@PathVariable String name){
		return es.findbyName(name); 
	}
	
	@GetMapping("/phone/{phone}")
	@ResponseStatus(HttpStatus.OK)
	public EmpTabel findbyname(@PathVariable long phone){
		return es.findbyPhone(phone); 
	}
	

	@GetMapping("/dept/{dept}")
	@ResponseStatus(HttpStatus.OK)
	public List<EmpTabel> findbyDept(@PathVariable String dept){
		return es.findbyDept(dept); 
	}
	
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleterecord(@PathVariable Integer id) {
        es.deletebyid(id);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	public EmpTabel completeupdate(@PathVariable Integer id,@RequestBody EmpTabel e2) {
		return es.updatefull(id,e2);
		}
	
	
	@PatchMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	public EmpTabel partialupdate(@PathVariable Integer id,@RequestBody EmpTabel e2) {
		return es.partialupdate(id,e2);
		}
	
}

