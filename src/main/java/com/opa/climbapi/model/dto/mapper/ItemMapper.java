package com.opa.climbapi.model.dto.mapper;

import org.springframework.stereotype.Component;
import com.opa.climbapi.model.Item;
import com.opa.climbapi.model.dto.in.ItemRequest;
import com.opa.climbapi.model.dto.out.ItemResponse;

@Component
public class ItemMapper {

    public ItemResponse mapToItemResponse(Item item) {
        return ItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .weight(item.getWeight())
                .calories(item.getCalories())
                .build();
    }

    public Item mapToItem(ItemRequest itemRequest) {
        return Item.builder()
                .name(itemRequest.getName())
                .weight(itemRequest.getWeight())
                .calories(itemRequest.getCalories())
                .build();
    }
}
