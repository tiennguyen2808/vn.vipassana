package com.vn.vipassana.domain.customer.service.impl;

import com.vn.vipassana.common.entity.ThucPhamNhapDauKhoa;
import com.vn.vipassana.domain.customer.dto.request.ThucPhamNhapDauKhoaRequestDto;
import com.vn.vipassana.domain.customer.dto.request.UpdateTonKhoRequestDto;
import com.vn.vipassana.domain.customer.dto.response.ThucPhamNhapDauKhoaResponseDto;
import com.vn.vipassana.domain.customer.mapper.ThucPhamNhapDauKhoaMapper;
import com.vn.vipassana.domain.customer.repository.KhoaThienRepository;
import com.vn.vipassana.domain.customer.repository.ThucPhamNhapDauKhoaRepository;
import com.vn.vipassana.domain.customer.service.ThucPhamNhapDauKhoaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.vn.vipassana.domain.customer.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;

/**
 * Service implementation cho ThucPhamNhapDauKhoa
 */
@Service
@RequiredArgsConstructor
public class ThucPhamNhapDauKhoaServiceImpl implements ThucPhamNhapDauKhoaService {
    
    private final ThucPhamNhapDauKhoaRepository repository;
    private final ThucPhamNhapDauKhoaMapper mapper;
    private final KhoaThienRepository khoaThienRepository;
    
    @Override
    public ThucPhamNhapDauKhoaResponseDto create(ThucPhamNhapDauKhoaRequestDto dto) {
        ThucPhamNhapDauKhoa entity = mapper.requestDtoToEntity(dto);
        // Load KhoaThien if maKhoaThien is provided
        if (dto.getMaKhoaThien() != null) {
            khoaThienRepository.findById(dto.getMaKhoaThien()).ifPresent(entity::setKhoaThien);
        }
        ThucPhamNhapDauKhoa saved = repository.save(entity);
        return mapper.entityToResponseDto(saved);
    }
    
    @Override
    public ThucPhamNhapDauKhoaResponseDto update(String id, ThucPhamNhapDauKhoaRequestDto dto) {
        Optional<ThucPhamNhapDauKhoa> existing = repository.findById(id);
        if (existing.isPresent()) {
            ThucPhamNhapDauKhoa entity = existing.get();
            mapper.updateEntityFromDto(dto, entity);
            // Load KhoaThien if maKhoaThien is provided
            if (dto.getMaKhoaThien() != null) {
                khoaThienRepository.findById(dto.getMaKhoaThien()).ifPresent(entity::setKhoaThien);
            }
            ThucPhamNhapDauKhoa updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
    
    @Override
    public Optional<ThucPhamNhapDauKhoaResponseDto> getById(String id) {
        return repository.findById(id)
                .map(mapper::entityToResponseDto);
    }
    
    @Override
    public PageDto<ThucPhamNhapDauKhoaResponseDto> getAll(int pageNumber, int pageSize) {
        Page<ThucPhamNhapDauKhoa> page = repository.findAll(PageRequest.of(pageNumber, pageSize));
        List<ThucPhamNhapDauKhoaResponseDto> content = page.getContent()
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
    
    @Override
    public ThucPhamNhapDauKhoaResponseDto updateTonKho(String maKhoaThien, String maNguyenLieu, UpdateTonKhoRequestDto dto) {
        Optional<ThucPhamNhapDauKhoa> existing = repository.findByKhoaThien_MaAndNguyenLieu_Ma(maKhoaThien, maNguyenLieu);
        if (existing.isPresent()) {
            ThucPhamNhapDauKhoa entity = existing.get();
            // Update inventory fields
            if (dto.getSoLuongNhap30Nguoi() != null) {
                entity.setSoLuongNhap30Nguoi(dto.getSoLuongNhap30Nguoi());
            }
            if (dto.getSoLuongNhap90Nguoi() != null) {
                entity.setSoLuongNhap90Nguoi(dto.getSoLuongNhap90Nguoi());
            }
            if (dto.getTonCuoiKhoa() != null) {
                entity.setTonCuoiKhoa(dto.getTonCuoiKhoa());
            }
            if (dto.getSoLuongNhapDauKhoa() != null) {
                entity.setSoLuongNhapDauKhoa(dto.getSoLuongNhapDauKhoa());
            }
            if (dto.getGhiChu() != null) {
                entity.setGhiChu(dto.getGhiChu());
            }
            ThucPhamNhapDauKhoa updated = repository.save(entity);
            return mapper.entityToResponseDto(updated);
        }
        return null;
    }
}
