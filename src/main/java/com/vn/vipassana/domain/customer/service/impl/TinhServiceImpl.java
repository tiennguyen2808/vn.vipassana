package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.Tinh;
import com.vn.vipassana.domain.customer.dto.request.TinhRequestDto;
import com.vn.vipassana.domain.customer.dto.response.TinhResponseDto;
import com.vn.vipassana.domain.customer.mapper.TinhMapper;
import com.vn.vipassana.domain.customer.repository.TinhRepository;
import com.vn.vipassana.domain.customer.service.TinhService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho Tinh
 */
@Service
@RequiredArgsConstructor
public class TinhServiceImpl implements TinhService {
    
    private final TinhRepository repository;
    private final TinhMapper mapper;
    
    @Override
    public TinhResponseDto create(TinhRequestDto dto) {
        Tinh entity = mapper.requestDtoToEntity(dto);
        Tinh saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public TinhResponseDto update(String id, TinhRequestDto dto) {
        Optional<Tinh> existing = repository.findById(id);
        if (existing.isPresent()) {
            Tinh entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            Tinh updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<TinhResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<TinhResponseDto> getAll(int pageNumber, int pageSize) {
        Page<Tinh> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<TinhResponseDto> content = page.getContent()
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
