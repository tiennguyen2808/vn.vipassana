package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.ThucDon;
import com.vn.vipassana.domain.customer.dto.request.ThucDonRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucDonResponseDto;
import com.vn.vipassana.domain.customer.mapper.ThucDonMapper;
import com.vn.vipassana.domain.customer.repository.ThucDonRepository;
import com.vn.vipassana.domain.customer.service.ThucDonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho ThucDon
 */
@Service
@RequiredArgsConstructor
public class ThucDonServiceImpl implements ThucDonService {
    
    private final ThucDonRepository repository;
    private final ThucDonMapper mapper;
    
    @Override
    public ThucDonResponseDto create(ThucDonRequestDto dto) {
        ThucDon entity = mapper.requestDtoToEntity(dto);
        ThucDon saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public ThucDonResponseDto update(String id, ThucDonRequestDto dto) {
        Optional<ThucDon> existing = repository.findById(id);
        if (existing.isPresent()) {
            ThucDon entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            ThucDon updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<ThucDonResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<ThucDonResponseDto> getAll(int pageNumber, int pageSize) {
        Page<ThucDon> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<ThucDonResponseDto> content = page.getContent()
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
