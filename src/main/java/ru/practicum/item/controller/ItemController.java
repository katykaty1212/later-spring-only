package ru.practicum.item.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.practicum.item.comments.model.CommentDto;
import ru.practicum.item.service.ItemService;
import ru.practicum.item.model.ItemRequestDto;
import ru.practicum.item.model.ItemResponseDto;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/items")
public class ItemController {
    private final ItemService itemService;

    @GetMapping
    public List<ItemResponseDto> findAllItemsByUser(@RequestHeader("X-Sharer-User-Id") Long ownerId) {
        return itemService.findAllItemsByUser(ownerId);
    }

    @GetMapping("/{itemId}")
    public ItemResponseDto findItemById(@PathVariable Long itemId) {
        return itemService.findItemById(itemId);
    }

    @PostMapping
    public ItemResponseDto createNewItem(@Validated(ItemRequestDto.OnCreate.class)
                                         @RequestBody ItemRequestDto dto,
                                         @RequestHeader("X-Sharer-User-Id") Long ownerId) {

        return itemService.createItem(dto, ownerId);
    }

    @PatchMapping("/{itemId}")
    public ItemResponseDto updateItem(@Validated(ItemRequestDto.OnUpdate.class)
                                      @RequestBody ItemRequestDto dto,
                                      @PathVariable Long itemId,
                                      @RequestHeader("X-Sharer-User-Id") Long ownerId) {
        return itemService.updateItem(dto, itemId, ownerId);
    }

    @DeleteMapping("/{itemId}")
    public void deleteItem(@PathVariable Long itemId,
                           @RequestHeader("X-Sharer-User-Id") Long ownerId) {
        itemService.deleteItem(itemId, ownerId);
    }

    @GetMapping("/search")
    public List<ItemResponseDto> searchItems(@RequestParam String text) {
        return itemService.searchItems(text);
    }

    @PostMapping("/{itemId}/comment")
    public CommentDto addComment(@PathVariable Long itemId,
                                 @RequestHeader("X-Sharer-User-Id") Long userId,
                                 @RequestBody String text) {
        return itemService.addComment(itemId, userId, text);
    }
}