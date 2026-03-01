package com.vn.vipassana.common.entity;

/**
 * Enum đại diện cho nhóm món ăn
 */
public enum NhomMonAn {
    CONG_DINH("Món cố định"),
    LINH_HOAT("Món linh hoạt"),
    MON_CHINH("Món chính"),
    MON_PHU("Món phụ"),
    SUA_CHE("Sữa hoặc chè"),
    HOA_QUA("Hoa quả");
    
    private final String displayName;
    
    NhomMonAn(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
