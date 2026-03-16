package com.entelens.pagination.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.entelens.pagination.entity.IceCreamProduct;
import com.entelens.pagination.repository.IceCreamProductRepository;

@Service
public class IceCreamProductService {

    private final IceCreamProductRepository repository;

    public IceCreamProductService(IceCreamProductRepository repository) {
        this.repository = repository;
    }

    public Page<IceCreamProduct> findAll(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }
}
