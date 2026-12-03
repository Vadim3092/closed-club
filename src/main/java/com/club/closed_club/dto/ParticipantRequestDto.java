package com.club.closed_club.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ParticipantRequestDto(@NotBlank(message = "Введите имя") String firstName,
                                    @NotBlank(message = "Введите отчество" ) String middleName,
                                    @NotBlank(message = "Введите фамилию" ) String lastName,
                                    @NotNull(message = "Возраст обязателен")
                                    @Min(value = 18, message = "Регистрация только с 18 лет") Integer age ) {
}