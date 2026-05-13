package ru.practicum.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.practicum.booking.model.Booking;
import ru.practicum.booking.model.BookingRequestDto;
import ru.practicum.booking.model.BookingResponseDto;
import ru.practicum.item.model.Item;
import ru.practicum.user.model.User;

@Mapper(componentModel =  "spring")
public interface BookingMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "WAITING")
    Booking toBooking(BookingRequestDto dto, Item item, User booker);

    @Mapping(target = "itemId", source = "item.id")
    @Mapping(target = "bookerId", source = "booker.id")
    BookingResponseDto toDto(Booking booking);
}