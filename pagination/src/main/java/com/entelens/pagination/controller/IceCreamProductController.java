package com.entelens.pagination.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entelens.pagination.entity.IceCreamProduct;
import com.entelens.pagination.repository.IceCreamProductRepository;
import com.entelens.pagination.service.IceCreamProductService;

/**
 * Lazy Loading API
 */
@RestController
@RequestMapping("/api/icecreams")
@CrossOrigin
public class IceCreamProductController {

	private final IceCreamProductService service;

	private final IceCreamProductRepository repository;

	public IceCreamProductController(IceCreamProductService service, IceCreamProductRepository repository) {
		this.service = service;
		this.repository = repository;
	}

	/*
	 * @GetMapping public Page<IceCreamProduct> getIceCreams(
	 * 
	 * @RequestParam(defaultValue = "0") int page,
	 * 
	 * @RequestParam(defaultValue = "30") int size ) { return service.findAll(page,
	 * size); }
	 */

	@GetMapping
	public Page<IceCreamProduct> getIceCreams(

			@RequestParam(name = "page", defaultValue = "0") int page,

			@RequestParam(name = "size", defaultValue = "30") int size) {
		return service.findAll(page, size);
	}

	@GetMapping("/api/icecreams/all")
	public List<IceCreamProduct> getAllIceCreams() {
		return repository.findAll(); // No pagination
	}

	/*
	 * @GetMapping("/api/icecreams") public Page<IceCreamProduct> getIceCreams(
	 * 
	 * @RequestParam int page,
	 * 
	 * @RequestParam int size) { return repository.findAll(PageRequest.of(page,
	 * size)); }
	 */

	/*
	 * @GetMapping public String test() { return "ICECREAM API OK"; }
	 */

}
