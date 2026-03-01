package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.PhanLoai;
import com.vn.vipassana.domain.customer.dto.request.PhanLoaiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.PhanLoaiResponseDto;
import com.vn.vipassana.domain.customer.mapper.PhanLoaiMapper;
import com.vn.vipassana.domain.customer.repository.PhanLoaiRepository;
import com.vn.vipassana.domain.customer.service.PhanLoaiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho PhanLoai
 */
@Service
@RequiredArgsConstructor
public class PhanLoaiServiceImpl implements PhanLoaiService {
    
    private final PhanLoaiRepository repository;
    private final PhanLoaiMapper mapper;
    
    @Override
    public PhanLoaiResponseDto create(PhanLoaiRequestDto dto) {
        PhanLoai entity = mapper.requestDtoToEntity(dto);
        PhanLoai saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public PhanLoaiResponseDto update(String id, PhanLoaiRequestDto dto) {
        Optional<PhanLoai> existing = repository.findById(id);
        if (existing.isPresent()) {
            PhanLoai entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            PhanLoai updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<PhanLoaiResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<PhanLoaiResponseDto> getAll(int pageNumber, int pageSize) {
        Page<PhanLoai> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<PhanLoaiResponseDto> content = page.getContent()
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
