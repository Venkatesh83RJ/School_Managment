package School_Managment.demo.Response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ApiResponse<T> {

    private LocalDateTime timestamp;

    private Integer statusCode;

    private String status;

    private String message;


    private T data;


    public static ApiResponse success(String message) {
        return ApiResponse.builder()
                .timestamp(LocalDateTime.now())
                .statusCode(200)
                .status("SUCCESS")
                .message(message)
                .build();
    }


    public static ApiResponse error(String message) {
        return ApiResponse.builder()
                .timestamp(LocalDateTime.now())
                .statusCode(400)
                .status("FAILED")
                .message(message)
                .build();
    }
}