package org.pavan.tagservice.exceptions;

import org.junit.jupiter.api.Test;
import org.pavan.tagservice.exceptions.Error;
import org.pavan.tagservice.exceptions.ExceptionHandlerControllerAdvise;
import org.pavan.tagservice.exceptions.TagAlreadyPresentException;
import org.pavan.tagservice.exceptions.TagNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ExceptionHandlerControllerAdviseTest {

    private final ExceptionHandlerControllerAdvise exceptionHandlerControllerAdvise = new  ExceptionHandlerControllerAdvise();

    @Test
    public void handleTagAlreadyPresentExceptionTest() {
        String message = String.format("Tag with name: %s already exists", "tag-name");
        TagAlreadyPresentException ex = new TagAlreadyPresentException(message);

        ResponseEntity<Error> error = exceptionHandlerControllerAdvise.handleTagAlreadyPresentException(ex);

        assertNotNull(error);
        assertEquals(HttpStatus.CONFLICT, error.getStatusCode());
        assertNotNull(error.getBody());
        assertEquals(ex.getMessage(), error.getBody().getMessage());
    }

    @Test
    public void handleTagNotFoundExceptionTest() {
        String message = String.format("Tag with id: %d already exists", 1);
        TagNotFoundException ex = new TagNotFoundException(message);

        ResponseEntity<Error> error = exceptionHandlerControllerAdvise.handleTagNotFoundException(ex);

        assertNotNull(error);
        assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
        assertNotNull(error.getBody());
        assertEquals(ex.getMessage(), error.getBody().getMessage());
    }
}
