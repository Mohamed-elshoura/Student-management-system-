package com.elshoura.jpa.errors.exception;

import lombok.Value;

@Value
public class StudentNotFoundException extends RuntimeException {
    int code=1000;
    String msg="Student Not Found";
    String description;
    public StudentNotFoundException(String description) {
        super(description);

        this.description=description ;
    }

}
