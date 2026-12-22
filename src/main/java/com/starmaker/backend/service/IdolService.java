package com.starmaker.backend.service;

import com.starmaker.backend.dto.IdolCreateRequest;
import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.entity.Idol;
import com.starmaker.backend.entity.IdolMember;
import com.starmaker.backend.repository.IdolRepository;
import lombok.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;




@Service
@RequiredArgsConstructor
public class IdolService {
    private final IdolRepository idolRepository;

    @Transactional(readOnly = true)
    public IdolDto indexIdolSite(String engName) {
        return idolRepository.findByName(engName)
                .map(IdolDto::fromEntity)
                .orElseThrow();
    }

    @Transactional
    public IdolDto updateIdol(IdolCreateRequest request, Long id) {
        Idol editIdolTarget = idolRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "존재하지 않는 아이돌입니다. ID: " + id
        ));
        editIdolTarget.patch(
                request.getName(),
                request.getEngName(),
                request.getGroupType(),
                request.getSex(),
                request.getDebut(),
                request.getFandomName());
        return IdolDto.fromEntity(editIdolTarget);
    }



    public String createIdolMember(Long id, IdolMember idolMember) {
        return null;
    }

    public ResponseEntity<IdolDto> deleteIdol(Long id) {
        return null;
    }
}
