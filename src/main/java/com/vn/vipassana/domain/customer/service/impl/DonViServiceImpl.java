package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.DonVi;
import com.vn.vipassana.domain.customer.dto.request.DonViRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DonViResponseDto;
import com.vn.vipassana.domain.customer.mapper.DonViMapper;
import com.vn.vipassana.domain.customer.repository.DonViRepository;
import com.vn.vipassana.domain.customer.service.DonViService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho DonVi
 */
@Service
@RequiredArgsConstructor
public class DonViServiceImpl implements DonViService {
    
    private final DonViRepository repository;
    private final DonViMapper mapper;
    
    @Override
    public DonViResponseDto create(DonViRequestDto dto) {
        DonVi entity = mapper.requestDtoToEntity(dto);
        DonVi saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public DonViResponseDto update(String id, DonViRequestDto dto) {
        Optional<DonVi> existing = repository.findById(id);
        if (existing.isPresent()) {
            DonVi entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            DonVi updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<DonViResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<DonViResponseDto> getAll(int pageNumber, int pageSize) {
        Page<DonVi> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<DonViResponseDto> content = page.getContent()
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
