package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.NgayThienSoLuongNguoi;
import com.vn.vipassana.domain.customer.dto.PageDto;
import com.vn.vipassana.domain.customer.dto.request.NgayThienSoLuongNguoiRequestDto;
import com.vn.vipassana.domain.customer.dto.response.NgayThienSoLuongNguoiResponseDto;
import com.vn.vipassana.domain.customer.mapper.NgayThienSoLuongNguoiMapper;
import com.vn.vipassana.domain.customer.repository.NgayThienSoLuongNguoiRepository;
import com.vn.vipassana.domain.customer.repository.SoLuongTongRepository;
import com.vn.vipassana.domain.customer.repository.SoLuongTSAnChieuRepository;
import com.vn.vipassana.domain.customer.repository.NgayThienRepository;
import com.vn.vipassana.domain.customer.service.NgayThienSoLuongNguoiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho NgayThienSoLuongNguoi
 */
@Service
@RequiredArgsConstructor
public class NgayThienSoLuongNguoiServiceImpl implements NgayThienSoLuongNguoiService {
    
    private final NgayThienSoLuongNguoiRepository repository;
    private final NgayThienSoLuongNguoiMapper mapper;
    private final SoLuongTongRepository soLuongTongRepository;
    private final SoLuongTSAnChieuRepository soLuongTSAnChieuRepository;
    private final NgayThienRepository ngayThienRepository;
    
    @Override
    public NgayThienSoLuongNguoiResponseDto create(NgayThienSoLuongNguoiRequestDto dto) {
        NgayThienSoLuongNguoi entity = mapper.requestDtoToEntity(dto);
        // Load references if provided
        if (dto.getMaSoLuongTong() != null) {
            soLuongTongRepository.findById(dto.getMaSoLuongTong()).ifPresent(entity::setSoLuongTong);
        }
        if (dto.getMaSoLuongTSAnChieu() != null) {
            soLuongTSAnChieuRepository.findById(dto.getMaSoLuongTSAnChieu()).ifPresent(entity::setSoLuongTSAnChieu);
        }
        if (dto.getMaNgayThien() != null) {
            ngayThienRepository.findById(dto.getMaNgayThien()).ifPresent(entity::setNgayThien);
        }
        NgayThienSoLuongNguoi saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public NgayThienSoLuongNguoiResponseDto update(String id, NgayThienSoLuongNguoiRequestDto dto) {
        Optional<NgayThienSoLuongNguoi> existing = repository.findById(id);
        if (existing.isPresent()) {
            NgayThienSoLuongNguoi entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            // Load references if provided
            if (dto.getMaSoLuongTong() != null) {
                soLuongTongRepository.findById(dto.getMaSoLuongTong()).ifPresent(entity::setSoLuongTong);
            }
            if (dto.getMaSoLuongTSAnChieu() != null) {
                soLuongTSAnChieuRepository.findById(dto.getMaSoLuongTSAnChieu()).ifPresent(entity::setSoLuongTSAnChieu);
            }
            if (dto.getMaNgayThien() != null) {
                ngayThienRepository.findById(dto.getMaNgayThien()).ifPresent(entity::setNgayThien);
            }
            NgayThienSoLuongNguoi updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<NgayThienSoLuongNguoiResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<NgayThienSoLuongNguoiResponseDto> getAll(int pageNumber, int pageSize) {
        Page<NgayThienSoLuongNguoi> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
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
