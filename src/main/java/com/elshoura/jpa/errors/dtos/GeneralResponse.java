package com.elshoura.jpa.errors.dtos;

public record GeneralResponse<T>(int code, T Body, String timeStamp) {
}
