package com.starmaker.backend.controller;

import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.service.MainService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class MainController {

    private final MainService mainService;

    @GetMapping
    public ModelAndView mainPage() {
        return new ModelAndView("forward:/index.html");
    }

    @GetMapping("/api/idolList")
    public List<IdolDto> indexIdolTeam() {
        return mainService.getIdolList();
    }
}
