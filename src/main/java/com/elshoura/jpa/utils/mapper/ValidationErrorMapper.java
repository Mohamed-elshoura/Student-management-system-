package com.elshoura.jpa.utils.mapper;


import com.elshoura.jpa.errors.dtos.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

import java.util.List;
@Slf4j
public class ValidationErrorMapper {

    public ValidationErrorMapper() {
        throw new IllegalStateException("ValidationErrorMapper class cannot be instantiated ");
    }
    public static ErrorResponse ValidationError(final ObjectError error){

    String errorMessage = ((FieldError)error).getField();
    String errorDescription =error.getDefaultMessage();

    log.error("Validation  massage on {}",errorMessage);
    log.error("Validation massage on {}",errorDescription);

    return new ErrorResponse(errorMessage,errorDescription);

    }
}
