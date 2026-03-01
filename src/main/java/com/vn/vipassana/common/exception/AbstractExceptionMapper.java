package com.vn.vipassana.common.exception;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

public class AbstractExceptionMapper {
    @Autowired
    private MessageSource validationMessageSource;

    protected String localizeMessage(String code, Object args[]) {
        Locale locale = LocaleContextHolder.getLocale();
        return validationMessageSource.getMessage(code, args, locale);
    }

    protected String localizeMessage(String code) {
        return localizeMessage(code, null);
    }

}
