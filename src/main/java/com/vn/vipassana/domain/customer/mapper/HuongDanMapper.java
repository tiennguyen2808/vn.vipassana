package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.HuongDan;
import com.vn.vipassana.domain.customer.dto.request.HuongDanRequestDto;
import com.vn.vipassana.domain.customer.dto.response.HuongDanResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho HuongDan
 */
@Mapper(componentModel = "spring")
public interface HuongDanMapper {
    
    HuongDan requestDtoToEntity(HuongDanRequestDto dto);
    
    HuongDanResponseDto entityToResponseDto(HuongDan entity);
    
    void updateEntityFromDto(HuongDanRequestDto dto, @MappingTarget HuongDan entity);
}
