package com.vn.vipassana.interceptor.aspect;

import com.vn.vipassana.common.entity.NguoiDung;
import com.vn.vipassana.domain.customer.repository.NguoiDungRepository;
import com.vn.vipassana.domain.customer.repository.NguoiDungVaiTroRepository;
import com.vn.vipassana.interceptor.annotation.HasPermission;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Aspect
@Component
@Slf4j
public class PermissionAspect {

    @Autowired
    private NguoiDungRepository nguoiDungRepository;

    @Autowired
    private NguoiDungVaiTroRepository nguoiDungVaiTroRepository;

    @Around("@annotation(hasPermission)")
    public Object checkPermission(ProceedingJoinPoint joinPoint, HasPermission hasPermission) throws Throwable {
        String requiredPermission = hasPermission.value();
        
        // Get current authenticated user from SecurityContext
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "user not authenticated");
        }

        // Get username/principal from authentication
        String mobileNumber = authentication.getName();
        
        // Fetch user from database
        NguoiDung nguoiDung = nguoiDungRepository.findByMobileNumber(mobileNumber);
        if (nguoiDung == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "user not found");
        }

        // Check if user has required permission
        boolean hasRequiredPermission = hasUserPermission(nguoiDung.getMa(), requiredPermission);
        
        if (!hasRequiredPermission) {
            log.warn("User {} attempted to access restricted resource without permission: {}", 
                     mobileNumber, requiredPermission);
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "insufficient permissions");
        }

        // Permission check passed, proceed with the method
        return joinPoint.proceed();
    }

    private boolean hasUserPermission(String maNguoiDung, String requiredPermission) {
        List<String> userPermissions = nguoiDungVaiTroRepository.findByNguoiDungMa(maNguoiDung)
                .stream()
                .map(uvt -> uvt.getVaiTro().getMaVaiTro())
                .collect(Collectors.toList());

        // Extract permission code from role (e.g., "QLB" -> "PERMISSION_QLB")
        return userPermissions.stream()
                .map(roleCode -> "PERMISSION_" + roleCode)
                .anyMatch(permission -> permission.equals(requiredPermission));
    }
}
