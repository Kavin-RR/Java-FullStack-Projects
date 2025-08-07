package com.example.demo1.RPservice;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo1.Entity.EntityRP;
import com.example.demo1.RPrepo.RepoRP;

@Service
public class ServiceRP {
	
@Autowired
RepoRP repo;

public EntityRP method(EntityRP details) {
	return this.repo.save(details);
}

public void del() {
	repo.deleteAll();
}
public List<EntityRP> getAllData() {
	return repo.findAll();
}
public Optional<EntityRP> search(int id){
	return repo.findById(id);
}
public void search2(int id){
	 repo.deleteById(id);
}

}
