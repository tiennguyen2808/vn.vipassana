package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.HuongDan;
import com.vn.vipassana.domain.customer.dto.request.HuongDanRequestDto;
import com.vn.vipassana.domain.customer.dto.response.HuongDanResponseDto;
import com.vn.vipassana.domain.customer.mapper.HuongDanMapper;
import com.vn.vipassana.domain.customer.repository.HuongDanRepository;
import com.vn.vipassana.domain.customer.service.HuongDanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho HuongDan
 */
@Service
@RequiredArgsConstructor
public class HuongDanServiceImpl implements HuongDanService {
    
    private final HuongDanRepository repository;
    private final HuongDanMapper mapper;
    
    @Override
    public HuongDanResponseDto create(HuongDanRequestDto dto) {
        HuongDan entity = mapper.requestDtoToEntity(dto);
        HuongDan saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public HuongDanResponseDto update(String id, HuongDanRequestDto dto) {
        Optional<HuongDan> existing = repository.findById(id);
        if (existing.isPresent()) {
            HuongDan entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            HuongDan updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<HuongDanResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<HuongDanResponseDto> getAll(int pageNumber, int pageSize) {
        Page<HuongDan> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<HuongDanResponseDto> content = page.getContent()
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
