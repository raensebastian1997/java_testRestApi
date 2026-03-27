package com.ismarianto.warehouse.repository;

import com.ismarianto.warehouse.model.Variant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VariantRepository extends JpaRepository<Variant, Long> {
}
