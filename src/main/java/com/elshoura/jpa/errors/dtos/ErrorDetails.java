package com.elshoura.jpa.errors.dtos;


import java.sql.Timestamp;

public record ErrorDetails(int code , String message, String description, String timestamp) {

}
