package com.club.closed_club.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record QrCodeResponseDto(Long id, UUID uuid, Boolean used, LocalDateTime usedAt, Long participantId) {
}