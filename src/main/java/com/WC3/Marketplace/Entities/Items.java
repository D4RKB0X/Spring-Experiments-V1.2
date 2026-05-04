package com.WC3.Marketplace.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Items {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be blank!")
    private String name;

    @Min(value = 0, message = "Gold cost cannot be negative!")
    private int goldCost;

    @Enumerated(EnumType.STRING)
    private ItemType rarityType;

    public Items() {}
    public Items(String name, int goldCost, ItemType rarityType) {
        this.name = name;
        this.goldCost = goldCost;
        this.rarityType = rarityType;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public ItemType getRarityType() { return rarityType; }
    public int getGoldCost() { return goldCost; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setRarityType(ItemType rarityType) { this.rarityType = rarityType; }
    public void setGoldCost(int goldCost) { this.goldCost = goldCost; }
}