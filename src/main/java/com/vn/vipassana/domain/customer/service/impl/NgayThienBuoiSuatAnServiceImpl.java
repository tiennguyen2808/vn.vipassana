package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NgayThienBuoiSuatAn;
import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.NgayThienBuoiSuatAnRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienBuoiSuatAnResponseDto;
import com.vn.vipassana.domain.customer.mapper.NgayThienBuoiSuatAnMapper;
import com.vn.vipassana.domain.customer.repository.NgayThienBuoiSuatAnRepository;
import com.vn.vipassana.domain.customer.repository.SuatAnRepository;
import com.vn.vipassana.domain.customer.repository.NgayThienRepository;
import com.vn.vipassana.domain.customer.repository.BuoiRepository;
import com.vn.vipassana.domain.customer.service.NgayThienBuoiSuatAnService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho Ngày thiền - Buổi - Suất ăn
 */
@Service
@RequiredArgsConstructor
public class NgayThienBuoiSuatAnServiceImpl implements NgayThienBuoiSuatAnService {
    
    private final NgayThienBuoiSuatAnRepository repository;
    private final NgayThienBuoiSuatAnMapper mapper;
    private final SuatAnRepository suatAnRepository;
    private final NgayThienRepository ngayThienRepository;
    private final BuoiRepository buoiRepository;
    
    @Override
    public NgayThienBuoiSuatAnResponseDto create(NgayThienBuoiSuatAnRequestDto dto) {
        NgayThienBuoiSuatAn entity = mapper.requestDtoToEntity(dto);
        // Load references if provided
        if (dto.getMaSuatAn() != null) {
            suatAnRepository.findById(dto.getMaSuatAn()).ifPresent(entity::setSuatAn);
        }
        if (dto.getMaNgayThien() != null) {
            ngayThienRepository.findById(dto.getMaNgayThien()).ifPresent(entity::setNgayThien);
        }
        if (dto.getMaBuoi() != null) {
            buoiRepository.findById(dto.getMaBuoi()).ifPresent(entity::setBuoi);
        }
        NgayThienBuoiSuatAn saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NgayThienBuoiSuatAnResponseDto update(String id, NgayThienBuoiSuatAnRequestDto dto) {
        Optional<NgayThienBuoiSuatAn> existing = repository.findById(id);
        if (existing.isPresent()) {
            NgayThienBuoiSuatAn entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            // Load references if provided
            if (dto.getMaSuatAn() != null) {
                suatAnRepository.findById(dto.getMaSuatAn()).ifPresent(entity::setSuatAn);
            }
            if (dto.getMaNgayThien() != null) {
                ngayThienRepository.findById(dto.getMaNgayThien()).ifPresent(entity::setNgayThien);
            }
            if (dto.getMaBuoi() != null) {
                buoiRepository.findById(dto.getMaBuoi()).ifPresent(entity::setBuoi);
            }
            NgayThienBuoiSuatAn updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NgayThienBuoiSuatAnResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NgayThienBuoiSuatAnResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NgayThienBuoiSuatAn> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        return new PageDto<>(
            page.getContent()
                .stream()
                .map(mapper::entityToResponseDto)
                .collect(Collectors.toList()),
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
