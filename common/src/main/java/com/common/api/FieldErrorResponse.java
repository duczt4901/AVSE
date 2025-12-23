package com.common.api;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FieldErrorResponse {

    private String field;
    private String message;
    private Object rejectedValue;

    public FieldErrorResponse(String field, String message, Object rejectedValue) {
        this.field = field;
        this.message = message;
        this.rejectedValue = rejectedValue;
    }
}

