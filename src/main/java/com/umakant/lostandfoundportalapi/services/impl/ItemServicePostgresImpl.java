package com.umakant.lostandfoundportalapi.services.impl;

import com.umakant.lostandfoundportalapi.dto.ItemDTO;
import com.umakant.lostandfoundportalapi.model.Item;
import com.umakant.lostandfoundportalapi.model.ItemReporter;
import com.umakant.lostandfoundportalapi.model.ItemStatus;
import com.umakant.lostandfoundportalapi.repositories.ItemReporterRepository;
import com.umakant.lostandfoundportalapi.repositories.ItemRepository;
import com.umakant.lostandfoundportalapi.services.ItemService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;


@Service
public class ItemServicePostgresImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final ItemReporterRepository itemReporterRepository;

    public ItemServicePostgresImpl(ItemRepository itemRepository, ItemReporterRepository itemReporterRepository) {
        this.itemRepository = itemRepository;
        this.itemReporterRepository = itemReporterRepository;
    }


    @Override
    public ItemDTO.ItemResponse createItem(ItemDTO.NewItem newItem) {
        ItemReporter itemReporter = itemReporterRepository.getItemReporterByReporterId(newItem.userReporterId);
        Item item = newItem.toItem(itemReporter);
        return ItemDTO.ItemResponse.getItemResponse(itemRepository.save(item));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemDTO.ItemResponse> getApprovedItems() {
        List<Item> itemList = itemRepository.findByStatus(ItemStatus.APPROVED);
        return ItemDTO.ItemResponse.getItemList(itemList);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemDTO.ItemResponse> getAllItems() {
        List<Item> itemList = itemRepository.findAll();
        return ItemDTO.ItemResponse.getItemList(itemList);
    }

    @Override
    public ItemDTO.ItemResponse approveItem(UUID id) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
        item.setStatus(ItemStatus.APPROVED);
        return ItemDTO.ItemResponse.getItemResponse(itemRepository.save(item));
    }

    @Override
    public void rejectItem(UUID id) {
        itemRepository.deleteById(id);
    }

    @Override
    public ItemDTO.ItemResponse claimItem(UUID id, UUID claimantId) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
        if (item.getStatus() != ItemStatus.APPROVED) {
            throw new RuntimeException("Only approved items can be claimed");
        }
        item.setStatus(ItemStatus.CLAIMED);
        item.setClaimantId(claimantId);
        return ItemDTO.ItemResponse.getItemResponse(itemRepository.save(item));
    }
}
