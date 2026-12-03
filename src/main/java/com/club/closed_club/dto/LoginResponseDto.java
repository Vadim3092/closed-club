package com.club.closed_club.dto;

import java.util.UUID;

public record LoginResponseDto(String fullName, UUID newQrCode) {
}