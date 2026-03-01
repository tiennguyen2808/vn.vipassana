package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.Mua;
import com.vn.vipassana.domain.customer.dto.request.MuaRequestDto;
import com.vn.vipassana.domain.customer.dto.response.MuaResponseDto;
import com.vn.vipassana.domain.customer.mapper.MuaMapper;
import com.vn.vipassana.domain.customer.repository.MuaRepository;
import com.vn.vipassana.domain.customer.service.MuaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho Mua
 */
@Service
@RequiredArgsConstructor
public class MuaServiceImpl implements MuaService {
    
    private final MuaRepository repository;
    private final MuaMapper mapper;
    
    @Override
    public MuaResponseDto create(MuaRequestDto dto) {
        Mua entity = mapper.requestDtoToEntity(dto);
        Mua saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public MuaResponseDto update(String id, MuaRequestDto dto) {
        Optional<Mua> existing = repository.findById(id);
        if (existing.isPresent()) {
            Mua entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            Mua updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<MuaResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<MuaResponseDto> getAll(int pageNumber, int pageSize) {
        Page<Mua> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<MuaResponseDto> content = page.getContent()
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
