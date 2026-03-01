package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.Mon;
import com.vn.vipassana.domain.customer.dto.request.MonRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MonResponseDto;
import com.vn.vipassana.domain.customer.mapper.MonMapper;
import com.vn.vipassana.domain.customer.repository.MonRepository;
import com.vn.vipassana.domain.customer.service.MonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho Mon
 */
@Service
@RequiredArgsConstructor
public class MonServiceImpl implements MonService {
    
    private final MonRepository repository;
    private final MonMapper mapper;
    
    @Override
    public MonResponseDto create(MonRequestDto dto) {
        Mon entity = mapper.requestDtoToEntity(dto);
        Mon saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public MonResponseDto update(String id, MonRequestDto dto) {
        Optional<Mon> existing = repository.findById(id);
        if (existing.isPresent()) {
            Mon entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            Mon updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<MonResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<MonResponseDto> getAll(int pageNumber, int pageSize) {
        Page<Mon> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<MonResponseDto> content = page.getContent()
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
