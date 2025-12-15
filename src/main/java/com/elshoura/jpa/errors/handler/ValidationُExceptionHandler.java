package com.elshoura.jpa.errors.handler;

import com.elshoura.jpa.errors.dtos.ErrorResponse;
import com.elshoura.jpa.errors.dtos.GeneralResponse;
import com.elshoura.jpa.utils.mapper.ValidationErrorMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

import static com.elshoura.jpa.utils.timming.TimeStamp.currentTimestampOfUtc;

import org.postgresql.util.PSQLException;
import org.postgresql.util.ServerErrorMessage;


@Slf4j
@ControllerAdvice
public class ValidationُExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GeneralResponse<ErrorResponse>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
    final List<ErrorResponse> erorResponse = e.getBindingResult()
            .getAllErrors()
            .stream()
            .map(ValidationErrorMapper::ValidationError)
            .toList();

    return new ResponseEntity(new GeneralResponse<>(200,erorResponse,currentTimestampOfUtc()),HttpStatus.BAD_REQUEST);

   }

   @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<GeneralResponse> handleDataIntegrityViolationException(DataIntegrityViolationException e){

       Throwable root = e.getRootCause();
       String detailMessage=e.getMessage();
       if (root instanceof PSQLException psqlEx) {

           String errorMessage = e.getRootCause() != null ? e.getRootCause().getMessage() : e.getMessage();

           ServerErrorMessage serverError = psqlEx.getServerErrorMessage();

           detailMessage = serverError != null ? serverError.getDetail() : psqlEx.getMessage();


       }
       return new ResponseEntity<>(new GeneralResponse<>(400,detailMessage , currentTimestampOfUtc()), HttpStatus.BAD_REQUEST);

   }

    /*@ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<List<GeneralErrorResponse<String>>> handleDataIntegrityViolationException(DataIntegrityViolationException e) {

        final List<GeneralErrorResponse<String>> errors = new ArrayList<>();

        Throwable root = e.getRootCause();

        // لو PSQLException، نجيب الـ Detail مباشرة
        String detailMessage;
        if (root instanceof PSQLException psqlEx) {
            ServerErrorMessage serverError = psqlEx.getServerErrorMessage();
            detailMessage = serverError != null ? serverError.getDetail() : psqlEx.getMessage();
        } else {
            detailMessage = root != null ? root.getMessage() : e.getMessage();
        }

        log.debug("Database error detail: {}", detailMessage);

        errors.add(
                new GeneralErrorResponse<>(
                        400,
                        detailMessage,
                        currentTimestampOfUtc()
                )
        );

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }*/


}
