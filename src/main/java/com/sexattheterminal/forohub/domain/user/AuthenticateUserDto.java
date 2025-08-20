package com.sexattheterminal.forohub.domain.user;

public record AuthenticateUserDto(
        String username,
        String password
) { }
