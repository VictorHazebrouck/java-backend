package com.openclassrooms.p3.dtos;

public record UserDto(
    Long id,
    String name,
    String email,
    String created_at,
    String updated_at
) {}
