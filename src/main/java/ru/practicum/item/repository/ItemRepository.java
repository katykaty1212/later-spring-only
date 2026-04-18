package ru.practicum.item.repository;

import ru.practicum.item.model.Item;

import java.util.List;
import java.util.Optional;

public interface ItemRepository {
    List<Item> findAllItemsByUser(Long ownerId);

    Optional<Item> findById(Long userId);

    Item saveItem(Item item);

    List<Item> search(String text);

    void deleteItem(Long itemId);
}