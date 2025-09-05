package com.umakant.lostandfoundportalapi.repositories;

import com.umakant.lostandfoundportalapi.model.Item;
import com.umakant.lostandfoundportalapi.model.ItemStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ItemRepository extends JpaRepository<Item, UUID> {
    List<Item> findByStatus(ItemStatus status);
}
