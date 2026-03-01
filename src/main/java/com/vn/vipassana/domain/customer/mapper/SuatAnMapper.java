package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.SuatAn;
import com.vn.vipassana.domain.customer.dto.request.SuatAnRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SuatAnResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * Mapper cho Suất ăn
 */
@Mapper(componentModel = "spring")
public interface SuatAnMapper {
    
    SuatAn requestDtoToEntity(SuatAnRequestDto dto);
    
    SuatAnResponseDto entityToResponseDto(SuatAn entity);
    
    void updateEntityFromDto(SuatAnRequestDto dto, @MappingTarget SuatAn entity);
}
