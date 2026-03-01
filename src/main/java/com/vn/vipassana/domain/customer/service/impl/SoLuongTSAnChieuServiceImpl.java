package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.SoLuongTSAnChieu;
import com.vn.vipassana.domain.customer.dto.request.SoLuongTSAnChieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SoLuongTSAnChieuResponseDto;
import com.vn.vipassana.domain.customer.mapper.SoLuongTSAnChieuMapper;
import com.vn.vipassana.domain.customer.repository.SoLuongTSAnChieuRepository;
import com.vn.vipassana.domain.customer.service.SoLuongTSAnChieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho SoLuongTSAnChieu
 */
@Service
@RequiredArgsConstructor
public class SoLuongTSAnChieuServiceImpl implements SoLuongTSAnChieuService {
    
    private final SoLuongTSAnChieuRepository repository;
    private final SoLuongTSAnChieuMapper mapper;
    
    @Override
    public SoLuongTSAnChieuResponseDto create(SoLuongTSAnChieuRequestDto dto) {
        SoLuongTSAnChieu entity = mapper.requestDtoToEntity(dto);
        SoLuongTSAnChieu saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public SoLuongTSAnChieuResponseDto update(String id, SoLuongTSAnChieuRequestDto dto) {
        Optional<SoLuongTSAnChieu> existing = repository.findById(id);
        if (existing.isPresent()) {
            SoLuongTSAnChieu entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            SoLuongTSAnChieu updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<SoLuongTSAnChieuResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<SoLuongTSAnChieuResponseDto> getAll(int pageNumber, int pageSize) {
        Page<SoLuongTSAnChieu> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<SoLuongTSAnChieuResponseDto> content = page.getContent()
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
