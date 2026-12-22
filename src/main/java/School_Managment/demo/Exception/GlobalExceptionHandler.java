package School_Managment.demo.Exception;

import School_Managment.demo.Response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiResponse<Void>> handleDuplicateResourceException(
            DuplicateResourceException ex) {

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .timestamp(LocalDateTime.now())
                        .statusCode(HttpStatus.CONFLICT.value())
                        .status("FAILED")
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceNotFoundException(
            ResourceNotFoundException ex) {

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .timestamp(LocalDateTime.now())
                        .statusCode(HttpStatus.NOT_FOUND.value())
                        .status("FAILED")
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<Void>> handleUnauthorizedException(
            UnauthorizedException ex) {

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .timestamp(LocalDateTime.now())
                        .statusCode(HttpStatus.UNAUTHORIZED.value())
                        .status("FAILED")
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(
            Exception ex) {

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .timestamp(LocalDateTime.now())
                        .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                        .status("FAILED")
                        .message(ex.getMessage())
                        .build();

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
