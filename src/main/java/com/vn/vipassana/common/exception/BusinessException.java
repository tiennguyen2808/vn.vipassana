package com.vn.vipassana.common.exception;

import org.springframework.http.HttpStatus;

public class BusinessException extends Exception {
    private static final long serialVersionUID = -3898376758650377301L;
    private HttpStatus        status;
    private String            message;
    private String            detailMessage;

    public BusinessException() {
    }

    public BusinessException(String message) {
        super(message);
        this.message = message;
    }

    public BusinessException(String message, String detailMessage) {
        super(message);
        this.message = message;
        this.detailMessage = detailMessage;
    }

    public BusinessException(HttpStatus status, String message) {
        super(message);
        this.status = status;
        this.message = message;
    }

    public BusinessException(HttpStatus status, String message, String detailMessage) {
        super(message);
        this.status = status;
        this.message = message;
        this.detailMessage = detailMessage;
    }

    public HttpStatus getStatus() {
        return status;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public String getDetailMessage() {
        return detailMessage;
    }
}