package com.btvn.thuchanhrehack.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ApiDataResponse <T>{
    private int status;
    private String message;
    private T data;
    private Object error;
    private HttpStatus httpStatus;

    public static <T> ApiDataResponse<T> success(T data, String message){
        return ApiDataResponse.<T>builder()
                .status(HttpStatus.OK.value())
                .message(message)
                .data(data)
                .error(null)
                .httpStatus(HttpStatus.OK)
                .build();
    }

    public static <T> ApiDataResponse<T> failure(HttpStatus httpStatus, String message, Object errorDetail){
        return ApiDataResponse.<T>builder()
                .status(httpStatus.value())
                .message(message)
                .data(null)
                .error(errorDetail)
                .httpStatus(httpStatus)
                .build();
    }
}
