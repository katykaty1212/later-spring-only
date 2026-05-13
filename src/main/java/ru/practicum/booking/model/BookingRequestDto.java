package ru.practicum.booking.model;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BookingRequestDto {
    @NotNull(message = "ID вещи обязательно.")
    private Long itemId;

    @NotNull(message = "Дата начала бронирования обязательна.")
    @FutureOrPresent(message = "Дата начала бронирования не может быть в прошлом.")
    private LocalDateTime start;

    @NotNull(message = "Дата окончания бронирования обязательна.")
    @Future(message = "Дата окончания бронирования не может быть в прошлом.")
    private LocalDateTime end;
}