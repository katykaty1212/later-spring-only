package ru.practicum.item;

import java.util.List;

public interface ItemService {
    List<ItemResponseDto> findAllItemsByUser(Long ownerId);

    ItemResponseDto findItemById(Long itemId);

    ItemResponseDto createItem(ItemRequestDto dto, Long ownerId);

    ItemResponseDto updateItem(ItemRequestDto dto, Long itemId, Long ownerId);

    void deleteItem(Long itemId, Long ownerId);

    List<ItemResponseDto> searchItems(String text);
}