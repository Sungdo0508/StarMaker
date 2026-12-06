package com.starmaker.backend.controller;

import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.entity.Idol;
import com.starmaker.backend.repository.IdolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class MainController {

    private final IdolRepository idolRepository;

    @GetMapping("/")
    public String mainPage() {
        return "main";
    }

    @ResponseBody
    @GetMapping("/api/idols")
    public List<IdolDto> indexIdolTeam() {
        return idolRepository.findAll()
                .stream()
                .map(IdolDto::fromEntity)
                .toList();
    }
}
