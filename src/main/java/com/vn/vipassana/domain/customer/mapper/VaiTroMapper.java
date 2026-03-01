package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NguoiDungVaiTro;
import com.vn.vipassana.common.entity.QuyenHan;
import com.vn.vipassana.common.entity.VaiTro;
import com.vn.vipassana.domain.customer.dto.request.VaiTroRequestDto;
import com.vn.vipassana.domain.customer.dto.response.QuyenHanDto;
import com.vn.vipassana.domain.customer.dto.response.VaiTroDto;
import com.vn.vipassana.domain.customer.dto.response.VaiTroResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VaiTroMapper {
    
    @Mapping(source = "ma", target = "ma")
    @Mapping(source = "maVaiTro", target = "maVaiTro")
    @Mapping(source = "tenVaiTro", target = "tenVaiTro")
    @Mapping(source = "moTa", target = "moTa")
    @Mapping(source = "quyenHans", target = "quyenHans")
    VaiTroDto toDto(VaiTro vaiTro);
    
    @Mapping(source = "ma", target = "ma")
    @Mapping(source = "tenVaiTro", target = "tenVaiTro")
    @Mapping(source = "moTa", target = "moTa")
    @Mapping(source = "nguoiTao", target = "nguoiTao")
    @Mapping(target = "thoiGianTao", expression = "java(vaiTro.getThoiGianTao() != null ? vaiTro.getThoiGianTao().toString() : null)")
    VaiTroResponseDto toResponseDto(VaiTro vaiTro);
    
    @Mapping(target = "ma", ignore = true)
    @Mapping(target = "maVaiTro", ignore = true)
    @Mapping(target = "nguoiTao", ignore = true)
    @Mapping(target = "thoiGianTao", ignore = true)
    @Mapping(target = "nguoiCapNhat", ignore = true)
    @Mapping(target = "thoiGianCapNhat", ignore = true)
    @Mapping(target = "quyenHans", ignore = true)
    VaiTro toEntity(VaiTroRequestDto requestDto);
    
    @Mapping(source = "ma", target = "maQuyenHan")
    @Mapping(source = "tenQuyenHan", target = "tenQuyenHan")
    @Mapping(source = "moTa", target = "moTa")
    QuyenHanDto toDto(QuyenHan quyenHan);
}
