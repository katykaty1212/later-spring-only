package ru.practicum.booking.service;

import ru.practicum.booking.model.BookingRequestDto;
import ru.practicum.booking.model.BookingResponseDto;
import ru.practicum.booking.model.BookingState;

import java.util.List;

public interface BookingService {
    BookingResponseDto findBookingById(Long bookingId, Long userId);

    List<BookingResponseDto> findAllBookingsByUser(Long userId, BookingState state);

    List<BookingResponseDto> getOwnerBookings(Long ownerId, BookingState state);

    BookingResponseDto createBooking(BookingRequestDto dto, Long bookerId);

    BookingResponseDto updateBookingStatus(Long bookingId, Long ownerId, boolean approved);
}