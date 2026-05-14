package ru.practicum.item.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.practicum.booking.mapper.BookingMapper;
import ru.practicum.booking.repository.BookingRepository;
import ru.practicum.exception.AccessDeniedException;
import ru.practicum.exception.NotFoundException;
import ru.practicum.item.comments.mapper.CommentMapper;
import ru.practicum.item.comments.model.CommentDto;
import ru.practicum.item.comments.repository.CommentRepository;
import ru.practicum.item.mapper.ItemMapperMapstruct;
import ru.practicum.item.model.Item;
import ru.practicum.item.comments.model.Comment;
import ru.practicum.item.model.ItemRequestDto;
import ru.practicum.item.model.ItemResponseDto;
import ru.practicum.item.repository.ItemRepository;
import ru.practicum.user.model.User;
import ru.practicum.user.service.UserService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final UserService userService;
    private final ItemMapperMapstruct itemMapperMapstruct;
    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;
    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;

    @Override
    public List<ItemResponseDto> findAllItemsByUser(Long ownerId) {
        return itemRepository.findAllByOwnerId(ownerId).stream()
                .map(this::loadBookingAndComments)
                .toList();
    }

    @Override
    public ItemResponseDto findItemById(Long itemId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new NotFoundException("Вещь с ID" + itemId + "не найдена."));

        return loadBookingAndComments(item);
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

        itemRepository.deleteById(itemId);
    }

    @Override
    public List<ItemResponseDto> searchItems(String text) {
        return itemRepository.search(text).stream()
                .map(itemMapperMapstruct::mapToDto)
                .toList();
    }

    @Override
    @Transactional
    public CommentDto addComment(Long itemId, Long userId, String text) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new NotFoundException("Вещь с ID " + itemId + " не найдена."));

        User author = userService.findUserEntityById(userId);

        bookingRepository.findFirstByItemIdAndBookerIdAndEndBefore(itemId, userId, LocalDateTime.now())
                .orElseThrow(() -> new IllegalArgumentException("Пользователь не брал эту вещь в аренду"));

        Comment comment = new Comment();
        comment.setText(text);
        comment.setItem(item);
        comment.setAuthor(author);

        commentRepository.save(comment);
        return commentMapper.toDto(comment);
    }

    private void saveItem(Item item) {
        itemRepository.save(item);
    }

    private ItemResponseDto loadBookingAndComments(Item item) {
        LocalDateTime now = LocalDateTime.now();
        ItemResponseDto dto = itemMapperMapstruct.mapToDto(item);

        bookingRepository.findFirstByItemIdAndEndBeforeOrderByEndDesc(item.getId(), now)
                .ifPresent(booking -> dto.setLastBooking(bookingMapper.toDto(booking)));

        bookingRepository.findFirstByItemIdAndStartAfterOrderByStartAsc(item.getId(), now)
                .ifPresent(booking -> dto.setNextBooking(bookingMapper.toDto(booking)));

        dto.setComments(
                commentRepository.findAllByItemId(item.getId())
                        .stream()
                        .map(commentMapper::toDto)
                        .toList()
        );

        return dto;
    }
}