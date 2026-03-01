package com.vn.vipassana.common.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class BusinessExceptionMapper extends AbstractExceptionMapper {
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorMessage> handleBusinessException(final BusinessException ex) {
        log.debug(ex.getDetailMessage(), ex);
        String code = ex.getMessage();
        if (ex.getStatus() != null) {
            return new ResponseEntity<>(new ErrorMessage(code, ex.getDetailMessage()), ex.getStatus());
        } else {
            return new ResponseEntity<>(new ErrorMessage(code, ex.getDetailMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
