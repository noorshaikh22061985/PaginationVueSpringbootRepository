package com.entelens.pagination.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.entelens.pagination.entity.IceCreamProduct;

public interface IceCreamProductRepository
        extends JpaRepository<IceCreamProduct, Long> {

    // Search by flavour (case-insensitive)
    Page<IceCreamProduct> findByFlavourIgnoreCase(
            String flavour, Pageable pageable);

    // Search by category (case-insensitive)
    Page<IceCreamProduct> findByCategoryIgnoreCase(
            String category, Pageable pageable);

    // Search by both flavour AND category
    Page<IceCreamProduct> findByFlavourIgnoreCaseAndCategoryIgnoreCase(
            String flavour, String category, Pageable pageable);
}
