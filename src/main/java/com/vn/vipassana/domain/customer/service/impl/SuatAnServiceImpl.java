package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.SuatAn;
import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.SuatAnRequestDto;
import com.vn.vipassana.domain.customer.dto.response.SuatAnResponseDto;
import com.vn.vipassana.domain.customer.mapper.SuatAnMapper;
import com.vn.vipassana.domain.customer.repository.SuatAnRepository;
import com.vn.vipassana.domain.customer.service.SuatAnService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho Suất ăn
 */
@Service
@RequiredArgsConstructor
public class SuatAnServiceImpl implements SuatAnService {
    
    private final SuatAnRepository repository;
    private final SuatAnMapper mapper;
    
    @Override
    public SuatAnResponseDto create(SuatAnRequestDto dto) {
        SuatAn entity = mapper.requestDtoToEntity(dto);
        SuatAn saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public SuatAnResponseDto update(String id, SuatAnRequestDto dto) {
        Optional<SuatAn> existing = repository.findById(id);
        if (existing.isPresent()) {
            SuatAn entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            SuatAn updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<SuatAnResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<SuatAnResponseDto> getAll(int pageNumber, int pageSize) {
        Page<SuatAn> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        return new PageDto<>(
            page.getContent()
                .stream()
                .map(mapper::entityToResponseDto)
                .collect(Collectors.toList()),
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
