package ru.practicum.item.service;

import ru.practicum.item.comments.model.CommentDto;
import ru.practicum.item.model.ItemRequestDto;
import ru.practicum.item.model.ItemResponseDto;

import java.util.List;

public interface ItemService {
    List<ItemResponseDto> findAllItemsByUser(Long ownerId);

    ItemResponseDto findItemById(Long itemId);

    ItemResponseDto createItem(ItemRequestDto dto, Long ownerId);

    ItemResponseDto updateItem(ItemRequestDto dto, Long itemId, Long ownerId);

    void deleteItem(Long itemId, Long ownerId);

    List<ItemResponseDto> searchItems(String text);

    CommentDto addComment(Long itemId, Long userId, String text);
}