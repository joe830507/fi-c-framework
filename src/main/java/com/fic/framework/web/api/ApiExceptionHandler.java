package com.fic.framework.web.api;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.fic.framework.dto.ApiError;
import com.fic.framework.service.NotFoundException;
import com.fic.framework.service.ValidationException;

/**
 * /api/** 的錯誤統一回傳 JSON：{ "message": "..." }
 * <ul>
 *   <li>ValidationException → 400，訊息直接給使用者</li>
 *   <li>NotFoundException → 404</li>
 *   <li>Spring MVC 內建例外（JSON 格式錯誤、參數型別錯誤、415 ...）→ 原狀態碼 + 通用訊息</li>
 *   <li>其他未預期例外 → 500，記 log，不外露內部訊息</li>
 * </ul>
 * 注意：404（無對應路徑）、405（方法不支援）發生在找到 Controller 之前，
 * 限定 basePackages 的 advice 不會套用，回應沒有 JSON body（前端會顯示 HTTP 狀態碼）。
 */
@RestControllerAdvice(basePackages = "com.fic.framework.web.api")
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Log log = LogFactory.getLog(ApiExceptionHandler.class);

    @ExceptionHandler(ValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError validation(ValidationException e) {
        return new ApiError(e.getMessage());
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiError notFound(NotFoundException e) {
        return new ApiError(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiError unexpected(Exception e) {
        log.error("API 發生未預期錯誤", e);
        return new ApiError("系統發生錯誤，請稍後再試");
    }

    /** Spring MVC 內建例外：保留狀態碼，body 換成 ApiError。 */
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers,
            HttpStatus status, WebRequest request) {
        if (status.is5xxServerError()) {
            log.error("API 發生錯誤", ex);
        }
        return super.handleExceptionInternal(ex, new ApiError(messageFor(status)), headers, status, request);
    }

    private static String messageFor(HttpStatus status) {
        switch (status) {
            case BAD_REQUEST:
                return "請求格式錯誤";
            case NOT_ACCEPTABLE:
            case UNSUPPORTED_MEDIA_TYPE:
                return "不支援的內容格式";
            default:
                return status.is5xxServerError() ? "系統發生錯誤，請稍後再試" : "請求無法處理";
        }
    }
}
