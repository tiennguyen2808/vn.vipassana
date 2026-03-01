package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NhaCungCapNguyenLieu;
import com.vn.vipassana.domain.customer.dto.request.NhaCungCapNguyenLieuRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NhaCungCapNguyenLieuResponseDto;
import com.vn.vipassana.domain.customer.mapper.NhaCungCapNguyenLieuMapper;
import com.vn.vipassana.domain.customer.repository.NhaCungCapNguyenLieuRepository;
import com.vn.vipassana.domain.customer.service.NhaCungCapNguyenLieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho NhaCungCapNguyenLieu
 */
@Service
@RequiredArgsConstructor
public class NhaCungCapNguyenLieuServiceImpl implements NhaCungCapNguyenLieuService {
    
    private final NhaCungCapNguyenLieuRepository repository;
    private final NhaCungCapNguyenLieuMapper mapper;
    
    @Override
    public NhaCungCapNguyenLieuResponseDto create(NhaCungCapNguyenLieuRequestDto dto) {
        NhaCungCapNguyenLieu entity = mapper.requestDtoToEntity(dto);
        NhaCungCapNguyenLieu saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NhaCungCapNguyenLieuResponseDto update(String id, NhaCungCapNguyenLieuRequestDto dto) {
        Optional<NhaCungCapNguyenLieu> existing = repository.findById(id);
        if (existing.isPresent()) {
            NhaCungCapNguyenLieu entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            NhaCungCapNguyenLieu updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NhaCungCapNguyenLieuResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NhaCungCapNguyenLieuResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NhaCungCapNguyenLieu> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<NhaCungCapNguyenLieuResponseDto> content = page.getContent()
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
