package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.DinhLuongThucTe;
import com.vn.vipassana.domain.customer.dto.request.DinhLuongThucTeRequestDto;
import com.vn.vipassana.domain.customer.dto.response.DinhLuongThucTeResponseDto;
import com.vn.vipassana.domain.customer.mapper.DinhLuongThucTeMapper;
import com.vn.vipassana.domain.customer.repository.DinhLuongThucTeRepository;
import com.vn.vipassana.domain.customer.service.DinhLuongThucTeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho DinhLuongThucTe
 */
@Service
@RequiredArgsConstructor
public class DinhLuongThucTeServiceImpl implements DinhLuongThucTeService {
    
    private final DinhLuongThucTeRepository repository;
    private final DinhLuongThucTeMapper mapper;
    
    @Override
    public DinhLuongThucTeResponseDto create(DinhLuongThucTeRequestDto dto) {
        DinhLuongThucTe entity = mapper.requestDtoToEntity(dto);
        DinhLuongThucTe saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public DinhLuongThucTeResponseDto update(String id, DinhLuongThucTeRequestDto dto) {
        Optional<DinhLuongThucTe> existing = repository.findById(id);
        if (existing.isPresent()) {
            DinhLuongThucTe entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            DinhLuongThucTe updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<DinhLuongThucTeResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<DinhLuongThucTeResponseDto> getAll(int pageNumber, int pageSize) {
        Page<DinhLuongThucTe> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<DinhLuongThucTeResponseDto> content = page.getContent()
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
