package za.co.tfradebe.book.dto;

import lombok.Data;

@Data
public class ErrorResponse {
    private String message;
    private String error;
}
