package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NhaCungCap;
import com.vn.vipassana.domain.customer.dto.request.NhaCungCapRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhaCungCapResponseDto;
import com.vn.vipassana.domain.customer.mapper.NhaCungCapMapper;
import com.vn.vipassana.domain.customer.repository.NhaCungCapRepository;
import com.vn.vipassana.domain.customer.service.NhaCungCapService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho NhaCungCap
 */
@Service
@RequiredArgsConstructor
public class NhaCungCapServiceImpl implements NhaCungCapService {
    
    private final NhaCungCapRepository repository;
    private final NhaCungCapMapper mapper;
    
    @Override
    public NhaCungCapResponseDto create(NhaCungCapRequestDto dto) {
        NhaCungCap entity = mapper.requestDtoToEntity(dto);
        NhaCungCap saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NhaCungCapResponseDto update(String id, NhaCungCapRequestDto dto) {
        Optional<NhaCungCap> existing = repository.findById(id);
        if (existing.isPresent()) {
            NhaCungCap entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            NhaCungCap updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NhaCungCapResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NhaCungCapResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NhaCungCap> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<NhaCungCapResponseDto> content = page.getContent()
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
