package com.vn.vipassana.domain.customer.mapper;

import com.vn.vipassana.common.entity.KhoaThien;
import com.vn.vipassana.domain.customer.dto.request.KhoaThienRequestDto;
import com.vn.vipassana.domain.customer.dto.response.KhoaThienResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper cho KhoaThien
 */
@Mapper(componentModel = "spring")
public interface KhoaThienMapper {
    
    KhoaThien requestDtoToEntity(KhoaThienRequestDto dto);
    
    KhoaThienResponseDto entityToResponseDto(KhoaThien entity);
    
    void updateEntityFromDto(KhoaThienRequestDto dto, @MappingTarget KhoaThien entity);
}
