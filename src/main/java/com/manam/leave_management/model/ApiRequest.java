package com.manam.leave_management.model;


import lombok.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder(builderMethodName = "lBuilder")
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ApiRequest<T> {

   
    private String loginId;
    private String token;
   
    private T payload;

    @Builder.Default
    private Map<String, Object> meta = Collections.emptyMap();

    // Static factory method
    public static <T> ApiRequestBuilder<T> builder() {
        return new ApiRequestBuilder<T>();
    }

    // Custom fluent builder
    public static class ApiRequestBuilder<T> {
        
        private String loginId;
        private String token;
     
        private T payload;
        private Map<String, Object> meta = new HashMap<>();

      

        public ApiRequestBuilder<T> loginId(String loginId) {
            this.loginId = loginId;
            return this;
        }

      

      

        public ApiRequestBuilder<T> payload(T payload) {
            this.payload = payload;
            return this;
        }

        public ApiRequestBuilder<T> meta(Map<String, Object> meta) {
            this.meta = meta != null ? new HashMap<>(meta) : new HashMap<>();
            return this;
        }

        public ApiRequestBuilder<T> putMeta(String key, Object value) {
            this.meta.put(key, value);
            return this;
        }

        public ApiRequest<T> build() {
            ApiRequest<T> apiRequest = new ApiRequest<>();
           
            apiRequest.loginId = this.loginId;
         
            apiRequest.payload = this.payload;
            apiRequest.meta = meta.isEmpty() ? Collections.emptyMap() : Map.copyOf(meta);
            return apiRequest;
        }
    }
}