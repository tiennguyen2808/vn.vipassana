package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NgayThien;
import com.vn.vipassana.domain.customer.dto.request.NgayThienRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienResponseDto;
import com.vn.vipassana.domain.customer.mapper.NgayThienMapper;
import com.vn.vipassana.domain.customer.repository.NgayThienRepository;
import com.vn.vipassana.domain.customer.service.NgayThienService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho NgayThien
 */
@Service
@RequiredArgsConstructor
public class NgayThienServiceImpl implements NgayThienService {
    
    private final NgayThienRepository repository;
    private final NgayThienMapper mapper;
    
    @Override
    public NgayThienResponseDto create(NgayThienRequestDto dto) {
        NgayThien entity = mapper.requestDtoToEntity(dto);
        NgayThien saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NgayThienResponseDto update(String id, NgayThienRequestDto dto) {
        Optional<NgayThien> existing = repository.findById(id);
        if (existing.isPresent()) {
            NgayThien entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            NgayThien updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NgayThienResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NgayThienResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NgayThien> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<NgayThienResponseDto> content = page.getContent()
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
