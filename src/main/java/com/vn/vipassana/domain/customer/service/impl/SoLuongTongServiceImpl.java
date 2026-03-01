package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.SoLuongTong;
import com.vn.vipassana.domain.customer.dto.request.SoLuongTongRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SoLuongTongResponseDto;
import com.vn.vipassana.domain.customer.mapper.SoLuongTongMapper;
import com.vn.vipassana.domain.customer.repository.SoLuongTongRepository;
import com.vn.vipassana.domain.customer.service.SoLuongTongService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho SoLuongTong
 */
@Service
@RequiredArgsConstructor
public class SoLuongTongServiceImpl implements SoLuongTongService {
    
    private final SoLuongTongRepository repository;
    private final SoLuongTongMapper mapper;
    
    @Override
    public SoLuongTongResponseDto create(SoLuongTongRequestDto dto) {
        SoLuongTong entity = mapper.requestDtoToEntity(dto);
        SoLuongTong saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public SoLuongTongResponseDto update(String id, SoLuongTongRequestDto dto) {
        Optional<SoLuongTong> existing = repository.findById(id);
        if (existing.isPresent()) {
            SoLuongTong entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            SoLuongTong updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<SoLuongTongResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<SoLuongTongResponseDto> getAll(int pageNumber, int pageSize) {
        Page<SoLuongTong> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<SoLuongTongResponseDto> content = page.getContent()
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
