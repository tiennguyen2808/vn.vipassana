package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.KhoaThien;
import com.vn.vipassana.common.entity.ThucPhamNhapDauKhoa;
import com.vn.vipassana.domain.customer.dto.request.ThucPhamNhapDauKhoaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucPhamNhapDauKhoaResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho ThucPhamNhapDauKhoa
 */
@Mapper(componentModel = "spring")
public interface ThucPhamNhapDauKhoaMapper {
    
    @Mapping(target = "khoaThien", source = "maKhoaThien")
    ThucPhamNhapDauKhoa requestDtoToEntity(ThucPhamNhapDauKhoaRequestDto dto);
    
    @Mapping(target = "maKhoaThien", source = "khoaThien.ma")
    ThucPhamNhapDauKhoaResponseDto entityToResponseDto(ThucPhamNhapDauKhoa entity);
    
    @Mapping(target = "khoaThien", source = "maKhoaThien")
    void updateEntityFromDto(ThucPhamNhapDauKhoaRequestDto dto, @MappingTarget ThucPhamNhapDauKhoa entity);
    
    default KhoaThien mapStringToKhoaThien(String maKhoaThien) {
        if (maKhoaThien == null) {
            return null;
        }
        KhoaThien khoaThien = new KhoaThien();
        khoaThien.setMa(maKhoaThien);
        return khoaThien;
    }
}
