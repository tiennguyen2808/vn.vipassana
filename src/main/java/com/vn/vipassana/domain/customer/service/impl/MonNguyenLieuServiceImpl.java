package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.MonNguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.MonNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MonNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.mapper.MonNguyenLieuMapper;
import com.vn.vipassana.domain.customer.repository.MonNguyenLieuRepository;
import com.vn.vipassana.domain.customer.service.MonNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho MonNguyenLieu
 */
@Service
@RequiredArgsConstructor
public class MonNguyenLieuServiceImpl implements MonNguyenLieuService {
    
    private final MonNguyenLieuRepository repository;
    private final MonNguyenLieuMapper mapper;
    
    @Override
    public MonNguyenLieuResponseDto create(MonNguyenLieuRequestDto dto) {
        MonNguyenLieu entity = mapper.requestDtoToEntity(dto);
        MonNguyenLieu saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public MonNguyenLieuResponseDto update(String id, MonNguyenLieuRequestDto dto) {
        Optional<MonNguyenLieu> existing = repository.findById(id);
        if (existing.isPresent()) {
            MonNguyenLieu entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            MonNguyenLieu updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<MonNguyenLieuResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<MonNguyenLieuResponseDto> getAll(int pageNumber, int pageSize) {
        Page<MonNguyenLieu> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<MonNguyenLieuResponseDto> content = page.getContent()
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
