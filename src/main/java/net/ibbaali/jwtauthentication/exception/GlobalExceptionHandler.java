package net.ibbaali.jwtauthentication.exception;


import net.ibbaali.jwtauthentication.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExsitsExeception.class)
    public ResponseEntity<?> handleException(UserAlreadyExsitsExeception exception) {
        final var status = HttpStatus.CONFLICT.value();
        final var message = exception.getMessage();
        return ResponseEntity.status(status).body(generateApiResponse(status,message));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception exception) {
        final var status = HttpStatus.INTERNAL_SERVER_ERROR.value();
        final var message = exception.getMessage();
        return ResponseEntity.status(status).body(generateApiResponse(status,message));
    }

    private static ApiResponse generateApiResponse(int status, String message) {
        return new ApiResponse(status,message,Instant.now().toString());
    }
}
