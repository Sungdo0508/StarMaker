package com.starmaker.backend.service;

import com.starmaker.backend.dto.IdolCreateRequest;
import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.entity.Idol;
import com.starmaker.backend.entity.IdolMember;
import com.starmaker.backend.repository.IdolRepository;
import lombok.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class IdolService {
    private final IdolRepository idolRepository;

    @Transactional(readOnly = true)
    public List<IdolDto> indexIdol(String name) {
        return idolRepository.findByName(name)
                .stream()
                .map(IdolDto::fromEntity)
                .toList();
    }

    @Transactional
    public IdolDto updateIdol(String name, IdolCreateRequest idol) {
        Idol editIdolTarget = idolRepository.findByName(name).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "존재하지 않는 아이돌입니다."));
        editIdolTarget.patch(idol.getName(),
                idol.getGroupType(),
                idol.getSex(),
                idol.getDebut(),
                idol.getFandomName());
        return IdolDto.fromEntity(editIdolTarget);
    }

    public String createIdolMember(Long id, IdolMember idolMember) {
        return null;
    }
}
