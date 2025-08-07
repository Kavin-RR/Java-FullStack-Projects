package com.example.demo1.RpController;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo1.Entity.EntityRP;
import com.example.demo1.RPservice.ServiceRP;

@RequestMapping("/welcome")
@RestController("/RPSIT")

public class ControllerRp {
	@Autowired
	ServiceRP rs;
	
 
@GetMapping("/name/{data}")
public String name(@PathVariable String data) {
	return "Hii" + data;
}
@GetMapping("/getdata")
public List<EntityRP> alldata() {
	return rs.getAllData();
	}
@DeleteMapping("/del")
public void delete(){	
	rs.del();
}

@PostMapping("/postData")
public EntityRP method3(@RequestBody EntityRP st) {
	return this.rs.method(st);
}
@GetMapping("/search/{id}")
public Optional<EntityRP> search1(@PathVariable("id") int id){
	return rs.search(id);
}
@DeleteMapping("/del/{id}")
public void del1(@PathVariable("id") int id){
	 rs.search(id);
}

 

}

