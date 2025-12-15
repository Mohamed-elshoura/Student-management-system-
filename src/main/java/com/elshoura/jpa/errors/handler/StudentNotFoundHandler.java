package com.elshoura.jpa.errors.handler;

import com.elshoura.jpa.errors.dtos.ErrorDetails;
import com.elshoura.jpa.errors.exception.StudentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import static com.elshoura.jpa.utils.timming.TimeStamp.currentTimestampOfUtc;

@ControllerAdvice
public class StudentNotFoundHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleStudentNotFound(final StudentNotFoundException e){

        ErrorDetails errorDetails = new ErrorDetails
                (
                e.getCode(),
                e.getMsg(),
                e.getDescription(),
                currentTimestampOfUtc()
        );

        return new ResponseEntity<>(errorDetails,HttpStatus.OK);

    }

}
