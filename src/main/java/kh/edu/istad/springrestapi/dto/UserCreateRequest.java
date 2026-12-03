package kh.edu.istad.springrestapi.dto;

public record UserCreateRequest(
        String username,
        String password,
        String name
) {
}