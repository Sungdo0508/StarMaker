package com.starmaker.backend.service;

import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.entity.Idol;
import com.starmaker.backend.entity.IdolMember;
import com.starmaker.backend.repository.IdolRepository;
import lombok.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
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

    public String createIdolMember(Long id, IdolMember idolMember) {
        return null;
    }
}
