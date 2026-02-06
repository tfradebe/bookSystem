package za.co.tfradebe.book.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import za.co.tfradebe.book.dto.ErrorResponse;

@ControllerAdvice
public class GlobalControllerAdvice {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception exception) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setError("Error");
        errorResponse.setMessage(exception.getMessage());

        return new  ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBookNotFoundException(Exception exception) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setError("Error");
        errorResponse.setMessage(exception.getMessage());

        return new  ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
}
