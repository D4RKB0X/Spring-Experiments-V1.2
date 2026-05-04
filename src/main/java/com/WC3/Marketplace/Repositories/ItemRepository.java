package com.WC3.Marketplace.Repositories;

import com.WC3.Marketplace.Entities.ItemType;
import com.WC3.Marketplace.Entities.Items;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository <Items, Long> {
    List<Items> findByRarityType(ItemType rarityType);
}