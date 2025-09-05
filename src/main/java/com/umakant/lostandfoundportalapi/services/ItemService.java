package com.umakant.lostandfoundportalapi.services;

import com.umakant.lostandfoundportalapi.dto.ItemDTO;

import java.util.List;
import java.util.UUID;

public interface ItemService {
    ItemDTO.ItemResponse createItem(ItemDTO.NewItem request);
    List<ItemDTO.ItemResponse> getApprovedItems();
    List<ItemDTO.ItemResponse> getAllItems();
    ItemDTO.ItemResponse approveItem(UUID id);
    void rejectItem(UUID id);
    ItemDTO.ItemResponse claimItem(UUID id, UUID claimantId);
}
