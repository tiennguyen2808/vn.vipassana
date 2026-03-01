package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NgayThienBuoiSuatAn;
import com.vn.vipassana.common.entity.SuatAn;
import com.vn.vipassana.common.entity.NgayThien;
import com.vn.vipassana.common.entity.Buoi;
import com.vn.vipassana.domain.customer.dto.request.NgayThienBuoiSuatAnRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienBuoiSuatAnResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * Mapper cho Ngày thiền - Buổi - Suất ăn
 */
@Mapper(componentModel = "spring")
public interface NgayThienBuoiSuatAnMapper {
    
    @Mapping(target = "suatAn", source = "maSuatAn")
    @Mapping(target = "ngayThien", source = "maNgayThien")
    @Mapping(target = "buoi", source = "maBuoi")
    NgayThienBuoiSuatAn requestDtoToEntity(NgayThienBuoiSuatAnRequestDto dto);
    
    @Mapping(target = "maSuatAn", source = "suatAn.ma")
    @Mapping(target = "maNgayThien", source = "ngayThien.ma")
    @Mapping(target = "maBuoi", source = "buoi.ma")
    NgayThienBuoiSuatAnResponseDto entityToResponseDto(NgayThienBuoiSuatAn entity);
    
    @Mapping(target = "suatAn", source = "maSuatAn")
    @Mapping(target = "ngayThien", source = "maNgayThien")
    @Mapping(target = "buoi", source = "maBuoi")
    void updateEntityFromDto(NgayThienBuoiSuatAnRequestDto dto, @MappingTarget NgayThienBuoiSuatAn entity);
    
    default SuatAn mapStringToSuatAn(String ma) {
        if (ma == null) return null;
        SuatAn suatAn = new SuatAn();
        suatAn.setMa(ma);
        return suatAn;
    }
    
    default NgayThien mapStringToNgayThien(String ma) {
        if (ma == null) return null;
        NgayThien ngayThien = new NgayThien();
        ngayThien.setMa(ma);
        return ngayThien;
    }
    
    default Buoi mapStringToBuoi(String ma) {
        if (ma == null) return null;
        Buoi buoi = new Buoi();
        buoi.setMa(ma);
        return buoi;
    }
}
