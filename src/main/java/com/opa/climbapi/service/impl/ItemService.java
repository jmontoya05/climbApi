package com.opa.climbapi.service.impl;

import java.util.List;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.opa.climbapi.exception.ItemNotFoundException;
import com.opa.climbapi.model.CalculationRecord;
import com.opa.climbapi.model.Item;
import com.opa.climbapi.model.dto.in.ItemRequest;
import com.opa.climbapi.model.dto.mapper.ItemMapper;
import com.opa.climbapi.model.dto.out.ItemResponse;
import com.opa.climbapi.repository.CalculationRecordRepository;
import com.opa.climbapi.repository.ItemRepository;
import com.opa.climbapi.service.IItemService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemService implements IItemService {

    private final ItemRepository itemRepository;
    private final CalculationRecordRepository calculationRecordRepository;
    private final ItemMapper mapper;

    @Override
    public ItemResponse createItem(ItemRequest itemRequest) {
        Item item = mapper.mapToItem(itemRequest);
        item = itemRepository.save(item);
        return mapper.mapToItemResponse(item);
    }

    @Override
    public List<ItemResponse> getAllItems() {
        return itemRepository.findAll().stream()
                .map(mapper::mapToItemResponse)
                .toList();
    }

    @Override
    @Transactional
    public void deleteItem(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Item not found"));

        List<CalculationRecord> records = calculationRecordRepository.findAll();
        for (CalculationRecord record : records) {
            if (record.getSelectedItems().removeIf(i -> i.getId().equals(id))) {
                calculationRecordRepository.save(record);
            }
        }
        itemRepository.delete(item);
    }
}
