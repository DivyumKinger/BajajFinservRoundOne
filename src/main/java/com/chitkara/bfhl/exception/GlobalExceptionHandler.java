package com.chitkara.bfhl.exception;

import com.chitkara.bfhl.model.BfhlResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final String EMAIL = "divyum1737.be23@chitkara.edu.in";

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handleGlobalException(Exception ex, WebRequest request) {
        // Log the exception (optional)
        ex.printStackTrace();

        BfhlResponse response = new BfhlResponse(false, EMAIL, "An error occurred: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
