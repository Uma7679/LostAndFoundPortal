package com.umakant.lostandfoundportalapi.dto;

import com.umakant.lostandfoundportalapi.model.Item;
import com.umakant.lostandfoundportalapi.model.ItemReporter;
import com.umakant.lostandfoundportalapi.model.ItemStatus;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class ItemDTO {
    public static class NewItem{
        public String itemName;
        public UUID userReporterId;
        public String description;
        public boolean isLost;
        public ItemStatus status = ItemStatus.PENDING_APPROVAL;
        public UUID claimantId;

        public Item toItem(ItemReporter userReporterId){
            return new Item(null, itemName, userReporterId, description, isLost, status, claimantId, null);
        }
    }

    public static class ItemResponse {
        public UUID itemId;
        public String itemName;
        public ItemReporter userReporter;
        public String description;
        public boolean isLost;
        public ItemStatus status = ItemStatus.PENDING_APPROVAL;
        public UUID claimantId;
        public Instant createdAt;


        //constructor
        public ItemResponse(UUID itemId, String itemName, ItemReporter userReporter, String description, boolean isLost, ItemStatus status, UUID claimantId, Instant createdAt) {
            this.itemId = itemId;
            this.itemName = itemName;
            this.userReporter = userReporter;
            this.description = description;
            this.isLost = isLost;
            this.status = status;
            this.claimantId = claimantId;
            this.createdAt = createdAt;
        }

        public ItemResponse() {
        }

        public static ItemResponse getItemResponse(Item item){
            return new ItemResponse(item.getItemId(), item.getItemName(),item.getUserReporter(), item.getDescription(), item.isLost(), item.getStatus(), item.getClaimantId(), item.getCreatedAt());
        }

        public static List<ItemResponse> getItemList(List<Item> itemList){
            return itemList.stream().map(item ->
                    new ItemResponse(item.getItemId(), item.getItemName(),item.getUserReporter(), item.getDescription(), item.isLost(), item.getStatus(), item.getClaimantId(), item.getCreatedAt())
            ).toList();
        }
    }

}
