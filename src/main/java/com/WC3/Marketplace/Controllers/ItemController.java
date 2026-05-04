package com.WC3.Marketplace.Controllers;

import com.WC3.Marketplace.Entities.Items;
import com.WC3.Marketplace.Services.ItemService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/item")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public Items createInputItem(@Valid @RequestBody Items inputItem) {
        return itemService.createItem(inputItem.getName(), inputItem.getGoldCost(), inputItem.getRarityType());
    }

    @DeleteMapping("/{id}")
    public Items deleteInputItem(@PathVariable Long id) {
        return itemService.deleteItem(id);
    }

    @PatchMapping("/{id}/price")
    public Items updatePrice(@PathVariable Long id, @RequestParam int value) {
        return itemService.updateGoldCost(id, value);
    }

    @PatchMapping("/{id}/discount")
    public Items applyDiscount(@PathVariable Long id, @RequestParam double discount) {
        return itemService.applyDiscount(id, discount);
    }

    @GetMapping
    public List<Items> getAllItems() {
        return itemService.getAllItems();
    }
}
