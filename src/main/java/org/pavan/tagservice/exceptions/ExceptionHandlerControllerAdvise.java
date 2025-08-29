package org.pavan.tagservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerControllerAdvise {

    @ExceptionHandler(value=TagAlreadyPresentException.class)
    public ResponseEntity<Error> handleTagAlreadyPresentException(TagAlreadyPresentException ex) {
        Error error = new Error(ex.getMessage(), HttpStatus.CONFLICT.value());
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(value=TagNotFoundException.class)
    public ResponseEntity<Error> handleTagNotFoundException(TagNotFoundException ex) {
        Error error = new Error(ex.getMessage(), HttpStatus.NOT_FOUND.value());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

}
