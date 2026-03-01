package com.vn.vipassana.domain.customer.service;

import com.vn.vipassana.domain.customer.dto.PageDto;

import com.vn.vipassana.domain.customer.dto.request.NhomNguoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhomNguoiResponseDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface cho NhomNguoi
 */
public interface NhomNguoiService {
    
    NhomNguoiResponseDto create(NhomNguoiRequestDto dto);
    
    NhomNguoiResponseDto update(String id, NhomNguoiRequestDto dto);
    
    Optional<NhomNguoiResponseDto> getById(String id);
    
    PageDto<NhomNguoiResponseDto> getAll(int pageNumber, int pageSize);
    
    void delete(String id);
}
