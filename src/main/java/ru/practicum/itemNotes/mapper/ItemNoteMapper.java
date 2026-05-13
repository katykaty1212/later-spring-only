package ru.practicum.itemNotes.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.practicum.item.model.Item;
import ru.practicum.itemNotes.model.ItemNote;
import ru.practicum.itemNotes.model.ItemNoteDto;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface ItemNoteMapper {
    @Mapping(target = "id", ignore = true)
    ItemNote mapToItemNote(ItemNoteDto dto, Item item);

    @Mapping(target = "itemId", source = "item.id")
    @Mapping(target = "dateOfNote", source = "dateOfNote", qualifiedByName = "instantToString")
    ItemNoteDto mapToDto(ItemNote itemNote);

    @Named("instantToString")
    default String formatData(Instant instant) {
        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern("yyyy.MM.dd, hh:mm:ss")
                .withZone(ZoneId.of("UTC"));

        return formatter.format(instant);
    }

}