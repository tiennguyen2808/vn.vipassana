package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NguyenLieuDinhLuongNgay;
import com.vn.vipassana.domain.customer.dto.request.NguyenLieuDinhLuongNgayRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NguyenLieuDinhLuongNgayResponseDto;
import com.vn.vipassana.domain.customer.mapper.NguyenLieuDinhLuongNgayMapper;
import com.vn.vipassana.domain.customer.repository.NguyenLieuDinhLuongNgayRepository;
import com.vn.vipassana.domain.customer.service.NguyenLieuDinhLuongNgayService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho NguyenLieuDinhLuongNgay
 */
@Service
@RequiredArgsConstructor
public class NguyenLieuDinhLuongNgayServiceImpl implements NguyenLieuDinhLuongNgayService {
    
    private final NguyenLieuDinhLuongNgayRepository repository;
    private final NguyenLieuDinhLuongNgayMapper mapper;
    
    @Override
    public NguyenLieuDinhLuongNgayResponseDto create(NguyenLieuDinhLuongNgayRequestDto dto) {
        NguyenLieuDinhLuongNgay entity = mapper.requestDtoToEntity(dto);
        NguyenLieuDinhLuongNgay saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NguyenLieuDinhLuongNgayResponseDto update(String id, NguyenLieuDinhLuongNgayRequestDto dto) {
        Optional<NguyenLieuDinhLuongNgay> existing = repository.findById(id);
        if (existing.isPresent()) {
            NguyenLieuDinhLuongNgay entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            NguyenLieuDinhLuongNgay updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NguyenLieuDinhLuongNgayResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NguyenLieuDinhLuongNgayResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NguyenLieuDinhLuongNgay> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<NguyenLieuDinhLuongNgayResponseDto> content = page.getContent()
                .stream()
                .map(mapper::entityToResponseDto)
                .collect(Collectors.toList());
        return new PageDto<>(
            content,
            pageNumber,
            pageSize,
            page.getTotalElements(),
            page.getTotalPages(),
            page.isLast()
        );
    }
    
    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }
}
