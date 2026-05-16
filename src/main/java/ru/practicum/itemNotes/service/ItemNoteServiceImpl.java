package ru.practicum.itemNotes.service;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.practicum.item.model.Item;
import ru.practicum.item.repository.ItemRepository;
import ru.practicum.itemNotes.mapper.ItemNoteMapper;
import ru.practicum.itemNotes.model.ItemNote;
import ru.practicum.itemNotes.model.ItemNoteDto;
import ru.practicum.itemNotes.repository.ItemNoteRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemNoteServiceImpl implements ItemNoteService{
    private final ItemNoteRepository itemNoteRepository;
    private final ItemNoteMapper itemNoteMapper;
    private final ItemRepository itemRepository;

    @Override
    @Transactional
    public ItemNoteDto addNewItemNote(long userId, ItemNoteDto itemNoteDto) {
        Item item = itemRepository.findById(itemNoteDto.getItemId())
                .orElseThrow(() -> new RuntimeException("Вещь не найдена."));
        ItemNote itemNote = itemNoteRepository.save(itemNoteMapper.mapToItemNote(itemNoteDto, item));

        return itemNoteMapper.mapToDto(itemNote);
    }

    @Override
    public List<ItemNoteDto> searchNotesByUrl(String url, Long userId) {
        List<ItemNote> itemNotes = itemNoteRepository.findAllByItemOwnerIdAndItemNameContainingIgnoreCase(userId, url);
        return itemNotes.stream()
                .map(itemNoteMapper::mapToDto)
                .toList();
    }

    @Override
    public List<ItemNoteDto> searchNotesByTag(long userId, String tag) {
        List<ItemNote> itemNotes = itemNoteRepository.findAllByUserIdAndItemTag(userId, tag);
        return itemNotes.stream()
                .map(itemNoteMapper::mapToDto)
                .toList();
    }

    @Override
    public List<ItemNoteDto> listAllItemsWithNotes(long userId, int from, int size) {
        PageRequest page = PageRequest.of(from > 0 ? from / size : 0, size);
        return itemNoteRepository.findAllByItemOwnerId(userId, page)
                .map(itemNoteMapper::mapToDto)
                .getContent();
    }
}