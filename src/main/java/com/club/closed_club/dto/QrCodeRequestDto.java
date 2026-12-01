package com.club.closed_club.dto;


import jakarta.validation.constraints.NotNull;

public record QrCodeRequestDto(@NotNull(message = "id участника обязателен") Long participantId) {
}