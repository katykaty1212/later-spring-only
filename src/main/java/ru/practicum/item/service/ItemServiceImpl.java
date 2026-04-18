package ru.practicum.item.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.exception.AccessDeniedException;
import ru.practicum.exception.NotFoundException;
import ru.practicum.item.mapper.ItemMapperMapstruct;
import ru.practicum.item.model.Item;
import ru.practicum.item.model.ItemRequestDto;
import ru.practicum.item.model.ItemResponseDto;
import ru.practicum.item.repository.ItemRepository;
import ru.practicum.user.model.User;
import ru.practicum.user.service.UserService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final UserService userService;
    private final ItemMapperMapstruct itemMapperMapstruct;

    @Override
    public List<ItemResponseDto> findAllItemsByUser(Long ownerId) {
        return itemRepository.findAllItemsByUser(ownerId).stream()
                .map(itemMapperMapstruct::mapToDto)
                .toList();
    }

    @Override
    public ItemResponseDto findItemById(Long itemId) {
        return itemRepository.findById(itemId).map(itemMapperMapstruct::mapToDto)
                .orElseThrow(() -> new NotFoundException("Вещь с ID" + itemId + "не найдена."));
    }

    @Override
    public ItemResponseDto createItem(ItemRequestDto dto, Long ownerId) {
        User owner = userService.findUserEntityById(ownerId);
        Item item = itemMapperMapstruct.mapToItem(dto, owner);
        saveItem(item);
        return itemMapperMapstruct.mapToDto(item);
    }

    @Override
    public ItemResponseDto updateItem(ItemRequestDto dto, Long itemId, Long ownerId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new NotFoundException("Вещь с ID" + itemId + "не найдена."));

        if (!item.getOwner().getId().equals(ownerId)) {
            throw new AccessDeniedException("Редактировать можно только свои вещи");
        }

        itemMapperMapstruct.updateItemFromDto(dto, item);
        saveItem(item);
        return itemMapperMapstruct.mapToDto(item);
    }

    @Override
    public void deleteItem(Long itemId, Long ownerId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new NotFoundException("Вещь с ID" + itemId + "не найдена."));

        if (!item.getOwner().getId().equals(ownerId)) {
            throw new AccessDeniedException("Удалять можно только свои вещи");
        }

        itemRepository.deleteItem(itemId);
    }

    @Override
    public List<ItemResponseDto> searchItems(String text) {
        return itemRepository.search(text).stream()
                .map(itemMapperMapstruct::mapToDto)
                .toList();
    }

    private Item saveItem(Item item) {
        return itemRepository.saveItem(item);
    }
}