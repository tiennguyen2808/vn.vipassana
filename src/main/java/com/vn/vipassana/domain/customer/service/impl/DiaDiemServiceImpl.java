package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.DiaDiem;
import com.vn.vipassana.domain.customer.dto.request.DiaDiemRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DiaDiemResponseDto;
import com.vn.vipassana.domain.customer.mapper.DiaDiemMapper;
import com.vn.vipassana.domain.customer.repository.DiaDiemRepository;
import com.vn.vipassana.domain.customer.service.DiaDiemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho DiaDiem
 */
@Service
@RequiredArgsConstructor
public class DiaDiemServiceImpl implements DiaDiemService {
    
    private final DiaDiemRepository repository;
    private final DiaDiemMapper mapper;
    
    @Override
    public DiaDiemResponseDto create(DiaDiemRequestDto dto) {
        DiaDiem entity = mapper.requestDtoToEntity(dto);
        DiaDiem saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public DiaDiemResponseDto update(String id, DiaDiemRequestDto dto) {
        Optional<DiaDiem> existing = repository.findById(id);
        if (existing.isPresent()) {
            DiaDiem entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            DiaDiem updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<DiaDiemResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<DiaDiemResponseDto> getAll(int pageNumber, int pageSize) {
        Page<DiaDiem> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<DiaDiemResponseDto> content = page.getContent()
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
