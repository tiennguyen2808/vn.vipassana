package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.PhuongXa;
import com.vn.vipassana.domain.customer.dto.request.PhuongXaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PhuongXaResponseDto;
import com.vn.vipassana.domain.customer.mapper.PhuongXaMapper;
import com.vn.vipassana.domain.customer.repository.PhuongXaRepository;
import com.vn.vipassana.domain.customer.service.PhuongXaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho PhuongXa
 */
@Service
@RequiredArgsConstructor
public class PhuongXaServiceImpl implements PhuongXaService {
    
    private final PhuongXaRepository repository;
    private final PhuongXaMapper mapper;
    
    @Override
    public PhuongXaResponseDto create(PhuongXaRequestDto dto) {
        PhuongXa entity = mapper.requestDtoToEntity(dto);
        PhuongXa saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public PhuongXaResponseDto update(String id, PhuongXaRequestDto dto) {
        Optional<PhuongXa> existing = repository.findById(id);
        if (existing.isPresent()) {
            PhuongXa entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            PhuongXa updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<PhuongXaResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<PhuongXaResponseDto> getAll(int pageNumber, int pageSize) {
        Page<PhuongXa> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<PhuongXaResponseDto> content = page.getContent()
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
