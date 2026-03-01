package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NhomNguoi;
import com.vn.vipassana.domain.customer.dto.request.NhomNguoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhomNguoiResponseDto;
import com.vn.vipassana.domain.customer.mapper.NhomNguoiMapper;
import com.vn.vipassana.domain.customer.repository.NhomNguoiRepository;
import com.vn.vipassana.domain.customer.service.NhomNguoiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho NhomNguoi
 */
@Service
@RequiredArgsConstructor
public class NhomNguoiServiceImpl implements NhomNguoiService {
    
    private final NhomNguoiRepository repository;
    private final NhomNguoiMapper mapper;
    
    @Override
    public NhomNguoiResponseDto create(NhomNguoiRequestDto dto) {
        NhomNguoi entity = mapper.requestDtoToEntity(dto);
        NhomNguoi saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NhomNguoiResponseDto update(String id, NhomNguoiRequestDto dto) {
        Optional<NhomNguoi> existing = repository.findById(id);
        if (existing.isPresent()) {
            NhomNguoi entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            NhomNguoi updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NhomNguoiResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NhomNguoiResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NhomNguoi> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<NhomNguoiResponseDto> content = page.getContent()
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
