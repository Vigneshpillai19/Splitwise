package com.lld.splitwise.models.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder(toBuilder = true)
public class UserResponseDto {
    private UUID id;
    private String username;
    private String token;
}
