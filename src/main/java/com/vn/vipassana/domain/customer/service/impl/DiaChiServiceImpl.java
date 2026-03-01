package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.DiaChi;
import com.vn.vipassana.domain.customer.dto.request.DiaChiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DiaChiResponseDto;
import com.vn.vipassana.domain.customer.mapper.DiaChiMapper;
import com.vn.vipassana.domain.customer.repository.DiaChiRepository;
import com.vn.vipassana.domain.customer.service.DiaChiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho DiaChi
 */
@Service
@RequiredArgsConstructor
public class DiaChiServiceImpl implements DiaChiService {
    
    private final DiaChiRepository repository;
    private final DiaChiMapper mapper;
    
    @Override
    public DiaChiResponseDto create(DiaChiRequestDto dto) {
        DiaChi entity = mapper.requestDtoToEntity(dto);
        DiaChi saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public DiaChiResponseDto update(String id, DiaChiRequestDto dto) {
        Optional<DiaChi> existing = repository.findById(id);
        if (existing.isPresent()) {
            DiaChi entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            DiaChi updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<DiaChiResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<DiaChiResponseDto> getAll(int pageNumber, int pageSize) {
        Page<DiaChi> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<DiaChiResponseDto> content = page.getContent()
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
