package ru.practicum.booking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.booking.mapper.BookingMapper;
import ru.practicum.booking.model.Booking;
import ru.practicum.booking.model.BookingRequestDto;
import ru.practicum.booking.model.BookingResponseDto;
import ru.practicum.booking.model.BookingStatus;
import ru.practicum.booking.repository.BookingRepository;
import ru.practicum.exception.AccessDeniedException;
import ru.practicum.exception.NotFoundException;
import ru.practicum.item.model.Item;
import ru.practicum.item.repository.ItemRepository;
import ru.practicum.user.model.User;
import ru.practicum.user.service.UserService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
    private BookingRepository bookingRepository;
    private BookingMapper bookingMapper;
    private UserService userService;
    private ItemRepository itemRepository;

    @Override
    public BookingResponseDto findBookingById(Long bookingId, Long userId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Не найдена вещь при создании бронирования."));

        if (booking.getItem().getOwner().getId().equals(userId) || booking.getBooker().getId().equals(userId)) {
            return bookingMapper.toDto(booking);
        }

        throw new NotFoundException("Бронирование не найдено");
    }

    @Override
    public List<BookingResponseDto> findAllBookingsByUser(Long userId, String state) {
        List<Booking> bookings = bookingRepository.findAllByBookerIdOrderByStartDesc(userId);
        return filterAndMapBookings(bookings, state);
    }

    public List<BookingResponseDto> getOwnerBookings(Long ownerId, String state) {
        List<Booking> bookings = bookingRepository.findAllByOwnerIdOrderByStartDesc(ownerId);
        return filterAndMapBookings(bookings, state);
    }

    @Override
    public BookingResponseDto createBooking(BookingRequestDto dto, Long bookerId) {
        User booker = userService.findUserEntityById(bookerId);
        Item item = itemRepository.findById(dto.getItemId())
                .orElseThrow(() -> new NotFoundException("Не найдена вещь при создании бронирования."));

        if (!item.getAvailable()) {
            throw new IllegalArgumentException("Вещь недоступна для бронирования");
        }

        if (item.getOwner().getId().equals(bookerId)) {
            throw new NotFoundException("Владелец не может забронировать свою вещь");
        }

        if (!dto.getStart().isBefore(dto.getEnd())) {
            throw new IllegalArgumentException("Дата начала должна быть раньше даты окончания");
        }

        Booking booking = bookingMapper.toBooking(dto, item, booker);
        booking = bookingRepository.save(booking);
        return bookingMapper.toDto(booking);
    }

    @Override
    public BookingResponseDto updateBookingStatus(Long bookingId, Long ownerId, boolean approved) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Бронь не найдена."));

        if (!booking.getItem().getOwner().getId().equals(ownerId)){
            throw new AccessDeniedException("Статус может менять только владелец вещи.");
        }

        if (booking.getStatus() != BookingStatus.WAITING) {
            throw new IllegalArgumentException("Статус бронирования" + booking.getStatus());
        }

        booking.setStatus(approved ? BookingStatus.APPROVED : BookingStatus.REJECTED);
        bookingRepository.save(booking);
        return bookingMapper.toDto(booking);
    }

    private List<BookingResponseDto> filterAndMapBookings(List<Booking> bookings, String state) {
        LocalDateTime now = LocalDateTime.now();

        List<Booking> filtered = switch (state) {
            case "CURRENT" -> bookings.stream()
                    .filter(b -> b.getStart().isBefore(now)
                            && b.getEnd().isAfter(now)).toList();
            case "PAST" -> bookings.stream().filter(b -> b.getEnd().isBefore(now)).toList();
            case "FUTURE" -> bookings.stream().filter(b -> b.getStart().isAfter(now)).toList();
            case "WAITING" -> bookings.stream().filter(b -> b.getStatus() == BookingStatus.WAITING).toList();
            case "REJECTED" -> bookings.stream().filter(b -> b.getStatus() == BookingStatus.REJECTED).toList();
            default -> bookings;
        };

        return filtered.stream().map(bookingMapper::toDto).toList();
    }
}
