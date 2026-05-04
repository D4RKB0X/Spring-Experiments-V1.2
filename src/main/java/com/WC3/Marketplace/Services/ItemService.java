package com.WC3.Marketplace.Services;

import com.WC3.Marketplace.Entities.ItemType;
import com.WC3.Marketplace.Entities.Items;
import com.WC3.Marketplace.Repositories.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    private final ItemRepository itemRepo;

    public ItemService(ItemRepository itemRepo) {
        this.itemRepo = itemRepo;
    }

    public Items createItem(String name, int goldCost, ItemType rarityType){
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank nor null!");
        }

        if(goldCost < 0) {
            throw new IllegalArgumentException("Gold cost cannot be negative!");
        }

        if (rarityType == null) {
            throw new IllegalArgumentException("Rarity type cannot be null!");
        }

        Items inputItem = new Items();

        inputItem.setName(name);
        inputItem.setGoldCost(goldCost);
        inputItem.setRarityType(rarityType);

        return itemRepo.save(inputItem);
    }

    public Items deleteItem(Long id) {
        Items inputItem = itemRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found!"));

        itemRepo.deleteById(id);
        return inputItem;
    }

    public Items updateGoldCost(Long id, int newGoldCost) {
        if (newGoldCost < 0) {
            throw new IllegalArgumentException("Gold cost cannot be negative!");
        }

        Items inputItem = itemRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found!"));

        inputItem.setGoldCost(newGoldCost);

        return itemRepo.save(inputItem);
    }

    public Items applyDiscount(Long id, double discount) {
        if (discount < 0 || discount > 1) {
            throw new IllegalArgumentException("Discount must be between 0 and 1!");
        }

        Items inputItem = itemRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found!"));

        int newGoldCost = (int) Math.round(inputItem.getGoldCost() * (1 - discount));
        inputItem.setGoldCost(newGoldCost);

        return itemRepo.save(inputItem);
    }

    public List<Items> getItemsByRarity(ItemType rarityType) { return itemRepo.findByRarityType(rarityType); }
    public List<Items> getAllItems() {
        return itemRepo.findAll();
    }
}
