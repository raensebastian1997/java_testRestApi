package com.ismarianto.warehouse.repository;

import com.ismarianto.warehouse.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
