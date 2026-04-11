package ru.practicum.item;

import lombok.Data;
import ru.practicum.user.User;

@Data
public class Item {
    private Long itemId;
    private String name;
    private String description;
    private Boolean available;
    private User owner;
}