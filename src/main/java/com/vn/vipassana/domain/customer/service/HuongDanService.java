package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.HuongDanRequestDto;
import com.vn.vipassana.domain.customer.dto.response.HuongDanResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho HuongDan
 */
public interface HuongDanService {
    
    HuongDanResponseDto create(HuongDanRequestDto dto);
    
    HuongDanResponseDto update(String id, HuongDanRequestDto dto);
    
    Optional<HuongDanResponseDto> getById(String id);
    
    PageDto<HuongDanResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
