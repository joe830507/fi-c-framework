package com.fic.framework.service;

/**
 * 業務驗證失敗，訊息會直接顯示給使用者（HTTP 400）。
 */
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}
