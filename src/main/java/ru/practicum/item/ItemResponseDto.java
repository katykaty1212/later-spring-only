package ru.practicum.item;

import lombok.Data;

@Data
public class ItemResponseDto {
    private Long itemId;
    private String name;
    private String description;
    private Boolean available;
    private Long ownerId;
}