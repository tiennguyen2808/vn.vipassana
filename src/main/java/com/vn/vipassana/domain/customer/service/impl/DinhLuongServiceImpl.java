package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.DinhLuong;
import com.vn.vipassana.domain.customer.dto.request.DinhLuongRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DinhLuongResponseDto;
import com.vn.vipassana.domain.customer.mapper.DinhLuongMapper;
import com.vn.vipassana.domain.customer.repository.DinhLuongRepository;
import com.vn.vipassana.domain.customer.service.DinhLuongService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho DinhLuong
 */
@Service
@RequiredArgsConstructor
public class DinhLuongServiceImpl implements DinhLuongService {
    
    private final DinhLuongRepository repository;
    private final DinhLuongMapper mapper;
    
    @Override
    public DinhLuongResponseDto create(DinhLuongRequestDto dto) {
        DinhLuong entity = mapper.requestDtoToEntity(dto);
        DinhLuong saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public DinhLuongResponseDto update(String id, DinhLuongRequestDto dto) {
        Optional<DinhLuong> existing = repository.findById(id);
        if (existing.isPresent()) {
            DinhLuong entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            DinhLuong updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<DinhLuongResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<DinhLuongResponseDto> getAll(int pageNumber, int pageSize) {
        Page<DinhLuong> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<DinhLuongResponseDto> content = page.getContent()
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
