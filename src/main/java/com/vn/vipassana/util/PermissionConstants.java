package com.vn.vipassana.util;

public class PermissionConstants {
    // NMS: Nhóm mua sắm
    public static final String PERMISSION_NMS = "PERMISSION_NMS";
    
    // QLB: Quản lý bếp (Bếp trưởng)
    public static final String PERMISSION_QLB = "PERMISSION_QLB";
    
    // PTB: Phụ tá bếp (Bếp phó)
    public static final String PERMISSION_PTB = "PERMISSION_PTB";
    
    // SC: Sơ chế - Hầu cận
    public static final String PERMISSION_SC = "PERMISSION_SC";
    
    // NA: Phục vụ Nhà ăn
    public static final String PERMISSION_NA = "PERMISSION_NA";
    
    // PTK: Phụ trách khoá
    public static final String PERMISSION_PTK = "PERMISSION_PTK";

    private PermissionConstants() {
        throw new AssertionError("Cannot instantiate constants class");
    }
}
