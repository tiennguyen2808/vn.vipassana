package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NhomNguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.NhomNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhomNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.mapper.NhomNguyenLieuMapper;
import com.vn.vipassana.domain.customer.repository.NhomNguyenLieuRepository;
import com.vn.vipassana.domain.customer.service.NhomNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho NhomNguyenLieu
 */
@Service
@RequiredArgsConstructor
public class NhomNguyenLieuServiceImpl implements NhomNguyenLieuService {
    
    private final NhomNguyenLieuRepository repository;
    private final NhomNguyenLieuMapper mapper;
    
    @Override
    public NhomNguyenLieuResponseDto create(NhomNguyenLieuRequestDto dto) {
        NhomNguyenLieu entity = mapper.requestDtoToEntity(dto);
        NhomNguyenLieu saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NhomNguyenLieuResponseDto update(String id, NhomNguyenLieuRequestDto dto) {
        Optional<NhomNguyenLieu> existing = repository.findById(id);
        if (existing.isPresent()) {
            NhomNguyenLieu entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            NhomNguyenLieu updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NhomNguyenLieuResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NhomNguyenLieuResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NhomNguyenLieu> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<NhomNguyenLieuResponseDto> content = page.getContent()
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
