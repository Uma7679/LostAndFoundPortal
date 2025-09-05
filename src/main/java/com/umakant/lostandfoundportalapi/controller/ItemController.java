package com.umakant.lostandfoundportalapi.controller;


import com.umakant.lostandfoundportalapi.dto.ItemDTO;
import com.umakant.lostandfoundportalapi.model.ItemReporter;
import com.umakant.lostandfoundportalapi.services.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/item")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public ResponseEntity<ItemDTO.ItemResponse> create(@RequestBody ItemDTO.NewItem item) {
        return ResponseEntity.ok(itemService.createItem(item));
    }

    @GetMapping
    public ResponseEntity<List<ItemDTO.ItemResponse>> listApproved() {
        return ResponseEntity.ok(itemService.getApprovedItems());
    }

    @PostMapping("/{id}/claim")
    public ResponseEntity<ItemDTO.ItemResponse> claim(@PathVariable UUID id, @RequestParam UUID claimantId) {
        return ResponseEntity.ok(itemService.claimItem(id, claimantId));
    }
}
