package com.starmaker.backend.service;

import com.starmaker.backend.dto.IdolCreateRequest;
import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.entity.Idol;
import com.starmaker.backend.repository.IdolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RequiredArgsConstructor
@Service
public class MainService {
    private final IdolRepository idolRepository;

    @Transactional
    public IdolDto createIdol(IdolCreateRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new IllegalArgumentException("아이돌 이름을 입력해주세요.");
        }
        if (idolRepository.existsByName(request.getName())) {
            throw new IllegalArgumentException("이미 등록된 아이돌입니다.");
        }

        Idol idol = request.toEntity();
        Idol savedIdol = idolRepository.save(idol);
        return IdolDto.fromEntity(savedIdol);
    }
    @Transactional(readOnly = true)
    public List<IdolDto> getIdolList() {
        return idolRepository.findAll()
                .stream()
                .map(IdolDto::fromEntity)
                .toList();
    }
    @Transactional(readOnly = true)
    public IdolDto showIdol(String engName) {
        if (engName == null || engName.isBlank()) {
            throw new IllegalArgumentException("영어 이름이 없습니다.");
        }
        Idol getEngName =  idolRepository.findByEngName(engName).orElseThrow(() -> new IllegalArgumentException (
                "존재하지 않는 영어 이름입니다."));
        return IdolDto.fromEntity(getEngName);
    }
}

