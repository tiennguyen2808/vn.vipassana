package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.NgayThienSoLuongNguoi;
import com.vn.vipassana.common.entity.SoLuongTong;
import com.vn.vipassana.common.entity.SoLuongTSAnChieu;
import com.vn.vipassana.common.entity.NgayThien;
import com.vn.vipassana.domain.customer.dto.request.NgayThienSoLuongNguoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienSoLuongNguoiResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho NgayThienSoLuongNguoi
 */
@Mapper(componentModel = "spring")
public interface NgayThienSoLuongNguoiMapper {
    
    @Mapping(target = "soLuongTong", source = "maSoLuongTong")
    @Mapping(target = "soLuongTSAnChieu", source = "maSoLuongTSAnChieu")
    @Mapping(target = "ngayThien", source = "maNgayThien")
    NgayThienSoLuongNguoi requestDtoToEntity(NgayThienSoLuongNguoiRequestDto dto);
    
    @Mapping(target = "maSoLuongTong", source = "soLuongTong.ma")
    @Mapping(target = "maSoLuongTSAnChieu", source = "soLuongTSAnChieu.ma")
    @Mapping(target = "maNgayThien", source = "ngayThien.ma")
    NgayThienSoLuongNguoiResponseDto entityToResponseDto(NgayThienSoLuongNguoi entity);
    
    @Mapping(target = "soLuongTong", source = "maSoLuongTong")
    @Mapping(target = "soLuongTSAnChieu", source = "maSoLuongTSAnChieu")
    @Mapping(target = "ngayThien", source = "maNgayThien")
    void updateEntityFromDto(NgayThienSoLuongNguoiRequestDto dto, @MappingTarget NgayThienSoLuongNguoi entity);
    
    default SoLuongTong mapStringToSoLuongTong(String ma) {
        if (ma == null) {
            return null;
        }
        SoLuongTong soLuongTong = new SoLuongTong();
        soLuongTong.setMa(ma);
        return soLuongTong;
    }
    
    default SoLuongTSAnChieu mapStringToSoLuongTSAnChieu(String ma) {
        if (ma == null) {
            return null;
        }
        SoLuongTSAnChieu soLuongTSAnChieu = new SoLuongTSAnChieu();
        soLuongTSAnChieu.setMa(ma);
        return soLuongTSAnChieu;
    }
    
    default NgayThien mapStringToNgayThien(String ma) {
        if (ma == null) {
            return null;
        }
        NgayThien ngayThien = new NgayThien();
        ngayThien.setMa(ma);
        return ngayThien;
    }
}
