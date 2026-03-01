package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.NguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.mapper.NguyenLieuMapper;
import com.vn.vipassana.domain.customer.repository.NguyenLieuRepository;
import com.vn.vipassana.domain.customer.service.NguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho NguyenLieu
 */
@Service
@RequiredArgsConstructor
public class NguyenLieuServiceImpl implements NguyenLieuService {
    
    private final NguyenLieuRepository repository;
    private final NguyenLieuMapper mapper;
    
    @Override
    public NguyenLieuResponseDto create(NguyenLieuRequestDto dto) {
        NguyenLieu entity = mapper.requestDtoToEntity(dto);
        NguyenLieu saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NguyenLieuResponseDto update(String id, NguyenLieuRequestDto dto) {
        Optional<NguyenLieu> existing = repository.findById(id);
        if (existing.isPresent()) {
            NguyenLieu entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            NguyenLieu updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NguyenLieuResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NguyenLieuResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NguyenLieu> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<NguyenLieuResponseDto> content = page.getContent()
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
