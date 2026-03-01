package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.KhoaThien;
import com.vn.vipassana.domain.customer.dto.request.KhoaThienRequestDto;
import com.vn.vipassana.domain.customer.dto.response.KhoaThienResponseDto;
import com.vn.vipassana.domain.customer.mapper.KhoaThienMapper;
import com.vn.vipassana.domain.customer.repository.KhoaThienRepository;
import com.vn.vipassana.domain.customer.service.KhoaThienService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho KhoaThien
 */
@Service
@RequiredArgsConstructor
public class KhoaThienServiceImpl implements KhoaThienService {
    
    private final KhoaThienRepository repository;
    private final KhoaThienMapper mapper;
    
    @Override
    public KhoaThienResponseDto create(KhoaThienRequestDto dto) {
        KhoaThien entity = mapper.requestDtoToEntity(dto);
        KhoaThien saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public KhoaThienResponseDto update(String id, KhoaThienRequestDto dto) {
        Optional<KhoaThien> existing = repository.findById(id);
        if (existing.isPresent()) {
            KhoaThien entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            KhoaThien updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<KhoaThienResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<KhoaThienResponseDto> getAll(int pageNumber, int pageSize) {
        Page<KhoaThien> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<KhoaThienResponseDto> content = page.getContent()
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
