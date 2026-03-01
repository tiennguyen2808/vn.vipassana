package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.Buoi;
import com.vn.vipassana.domain.customer.dto.request.BuoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.BuoiResponseDto;
import com.vn.vipassana.domain.customer.mapper.BuoiMapper;
import com.vn.vipassana.domain.customer.repository.BuoiRepository;
import com.vn.vipassana.domain.customer.service.BuoiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho Buoi
 */
@Service
@RequiredArgsConstructor
public class BuoiServiceImpl implements BuoiService {
    
    private final BuoiRepository repository;
    private final BuoiMapper mapper;
    
    @Override
    public BuoiResponseDto create(BuoiRequestDto dto) {
        Buoi entity = mapper.requestDtoToEntity(dto);
        Buoi saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public BuoiResponseDto update(String id, BuoiRequestDto dto) {
        Optional<Buoi> existing = repository.findById(id);
        if (existing.isPresent()) {
            Buoi entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            Buoi updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<BuoiResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<BuoiResponseDto> getAll(int pageNumber, int pageSize) {
        Page<Buoi> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<BuoiResponseDto> content = page.getContent()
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
