package ru.practicum.item.model;

import lombok.Data;
import ru.practicum.request.model.ItemRequest;
import ru.practicum.user.model.User;

@Data
public class Item {
    private Long id;
    private String name;
    private String description;
    private Boolean available;
    private User owner;
    private ItemRequest request;
}