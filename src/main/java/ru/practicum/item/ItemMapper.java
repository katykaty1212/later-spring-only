package ru.practicum.item;

import ru.practicum.user.User;

public class ItemMapper {


    //Создание
    public static Item mapToItem(ItemRequestDto dto, User owner) {
        Item item = new Item();

        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setAvailable(dto.getAvailable());
        item.setOwner(owner);

        return item;
    }

    //Ответ клиенту
    public static ItemResponseDto mapToDto(Item item) {
        ItemResponseDto dto = new ItemResponseDto();

        dto.setItemId(item.getItemId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setAvailable(item.getAvailable());
        dto.setOwnerId(item.getOwner().getId());

        return dto;
    }

    public static void updateItemFromDto(Item oldItem, ItemRequestDto dto) {
        if (dto.getName() != null) {
            oldItem.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            oldItem.setDescription(dto.getDescription());
        }
        if (dto.getAvailable() != null) {
            oldItem.setAvailable(dto.getAvailable());
        }
    }
}