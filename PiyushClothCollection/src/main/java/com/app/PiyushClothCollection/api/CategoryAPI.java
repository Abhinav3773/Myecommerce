package com.app.PiyushClothCollection.api;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.PiyushClothCollection.entity.Category;
import com.app.PiyushClothCollection.repository.CategoryRepository;

@RestController
@RequestMapping("/category")
public class CategoryAPI {
	
	
	@Autowired
    private CategoryRepository categoryRepo;
	
	@GetMapping("/test")
	public ResponseEntity<List<Category>> getUserAddresses() throws IOException {
	    List<Category> categories = categoryRepo.findAll();
	    System.out.println("Fetched categories count: " + categories.size());
	    return new ResponseEntity<>(categories, HttpStatus.OK);
	}
}
