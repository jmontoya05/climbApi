package com.opa.climbapi.service;

import java.util.List;
import com.opa.climbapi.model.dto.in.ItemRequest;
import com.opa.climbapi.model.dto.out.ItemResponse;

public interface IItemService {
    ItemResponse createItem(ItemRequest itemRequest);

    List<ItemResponse> getAllItems();

    void deleteItem(Long id);
}
