package com.vn.vipassana.common.exception;

public class ErrorMessage {
    private String code;
    private String devMessage;

    public ErrorMessage() {
    }

    public ErrorMessage(String code, String message) {
        super();
        this.code = code;
        this.devMessage = message;
    }

    public ErrorMessage(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDevMessage() {
        return devMessage;
    }

    public void setDevMessage(String message) {
        this.devMessage = message;
    }
}