package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.ThucDonNguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.ThucDonNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucDonNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.mapper.ThucDonNguyenLieuMapper;
import com.vn.vipassana.domain.customer.repository.ThucDonNguyenLieuRepository;
import com.vn.vipassana.domain.customer.service.ThucDonNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho ThucDonNguyenLieu
 */
@Service
@RequiredArgsConstructor
public class ThucDonNguyenLieuServiceImpl implements ThucDonNguyenLieuService {
    
    private final ThucDonNguyenLieuRepository repository;
    private final ThucDonNguyenLieuMapper mapper;
    
    @Override
    public ThucDonNguyenLieuResponseDto create(ThucDonNguyenLieuRequestDto dto) {
        ThucDonNguyenLieu entity = mapper.requestDtoToEntity(dto);
        ThucDonNguyenLieu saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public ThucDonNguyenLieuResponseDto update(String id, ThucDonNguyenLieuRequestDto dto) {
        Optional<ThucDonNguyenLieu> existing = repository.findById(id);
        if (existing.isPresent()) {
            ThucDonNguyenLieu entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            ThucDonNguyenLieu updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<ThucDonNguyenLieuResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<ThucDonNguyenLieuResponseDto> getAll(int pageNumber, int pageSize) {
        Page<ThucDonNguyenLieu> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<ThucDonNguyenLieuResponseDto> content = page.getContent()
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
