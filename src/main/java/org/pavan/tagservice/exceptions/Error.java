package org.pavan.tagservice.exceptions;

import org.springframework.http.HttpStatus;

public class Error {

    private String message;
    private int status;

    public Error() {
    }

    public Error(String message, int status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
