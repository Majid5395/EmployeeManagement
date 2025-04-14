package com.manam.leave_management.model;



import com.fasterxml.jackson.annotation.JsonInclude;
import com.manam.leave_management.enums.ResponseStatus;

import lombok.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder(builderMethodName = "lBuilder")
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ApiResponse<T> {

    private String status;
    private String statusCode;
    private String statusDesc;
    private String loginId;
    private String token;
    private T data;
 

    @Builder.Default
    private Map<String, Object> meta = Collections.emptyMap();


    // ============================
    // ✅ Utility Factory Methods
    // ============================

    public static <T> ApiResponse<T> success(String sessionId, T value) {
        return ApiResponse.<T>builder()
                .status(ResponseStatus.SUCCESS.name())
                .statusCode(ResponseStatus.SUCCESS.code())
                .statusDesc(ResponseStatus.SUCCESS.message())
              
                .data(value)
                .build();
    }

    public static <T> ApiResponse<T> error(String sessionId, String serviceType, ResponseStatus status, String errorMsg, String description) {
        return ApiResponse.<T>builder()
                .status(status.name())
                .statusCode(status.code())
                .statusDesc(status.message())
             
               
              
                .build();
    }

    public static <T> ApiResponse<T> error(String sessionId, String serviceType, ResponseStatus status) {
        return ApiResponse.<T>builder()
                .status(status.name())
                .statusCode(status.code())
                .statusDesc(status.message())
               
                
                .build();
    }

    // ============================
    // ✅ Custom Builder
    // ============================


    public static <T> ApiResponseBuilder<T> builder() {
        return new ApiResponseBuilder<T>();
    }

    public static class ApiResponseBuilder<T> {
        private String status;
        private String statusCode;
        private String statusDesc;
        private String loginId;
        private String token;
        private T data;
      
        private Map<String, Object> meta = new HashMap<>(); // Use mutable map

        public ApiResponseBuilder<T> status(String status) {
            this.status = status;
            return this;
        }

        public ApiResponseBuilder<T> statusCode(String statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        public ApiResponseBuilder<T> statusDesc(String statusDesc) {
            this.statusDesc = statusDesc;
            return this;
        }

        public ApiResponseBuilder<T> loginId(String loginId) {
            this.loginId = loginId;
            return this;
        }

        public ApiResponseBuilder<T> token(String token) {
            this.token = token;
            return this;
        }

        public ApiResponseBuilder<T> data(T data) {
            this.data = data;
            return this;
        }

      

        public ApiResponseBuilder<T> meta(Map<String, Object> meta) {
            this.meta = meta != null ? new HashMap<>(meta) : new HashMap<>();
            return this;
        }

        public ApiResponseBuilder<T> putMeta(String key, Object value) {
            this.meta.put(key, value);
            return this;
        }

        public ApiResponse<T> build() {
            ApiResponse<T> apiResponse = new ApiResponse<>();
            apiResponse.status = this.status;
            apiResponse.statusCode = this.statusCode;
            apiResponse.statusDesc = this.statusDesc;
            apiResponse.loginId = this.loginId;
            apiResponse.token = this.token;
            apiResponse.data = this.data;
          
            apiResponse.meta = meta.isEmpty() ? Collections.emptyMap() : Map.copyOf(meta);
            return apiResponse;
        }
    }
}