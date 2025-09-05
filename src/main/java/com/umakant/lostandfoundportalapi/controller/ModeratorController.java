package com.umakant.lostandfoundportalapi.controller;


import com.umakant.lostandfoundportalapi.dto.ItemDTO;
import com.umakant.lostandfoundportalapi.services.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/moderator")
public class ModeratorController {
    private final ItemService itemService;

    public ModeratorController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public ResponseEntity<List<ItemDTO.ItemResponse>> listAll() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<ItemDTO.ItemResponse> approve(@PathVariable UUID id) {
        return ResponseEntity.ok(itemService.approveItem(id));
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<Void> reject(@PathVariable UUID id) {
        itemService.rejectItem(id);
        return ResponseEntity.noContent().build();
    }
}
