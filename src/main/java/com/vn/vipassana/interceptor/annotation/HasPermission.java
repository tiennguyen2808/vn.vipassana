package com.vn.vipassana.interceptor.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface HasPermission {
    /**
     * Permission code to check (e.g., "PERMISSION_QLB", "PERMISSION_NMS")
     */
    String value();
}
