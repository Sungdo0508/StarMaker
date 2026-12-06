package com.starmaker.backend.controller;


import com.starmaker.backend.dto.IdolCreateRequest;
import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.entity.IdolMember;
import com.starmaker.backend.service.IdolService;
import com.starmaker.backend.service.MainService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/idols")
@RequiredArgsConstructor
public class IdolController {

    private final IdolService idolService;
    private final MainService mainService;

    @PostMapping
    public IdolDto createIdolSite(@RequestBody IdolCreateRequest request) {
        return mainService.createIdol(request);
    }

    @GetMapping("/{name}")
    public List<IdolDto> indexIdolSite(@PathVariable("name") String name) {
        return idolService.indexIdol(name);
    }

    @PostMapping("/{name}/{id}")
    public String createIdolMember(@RequestBody Long id, IdolMember idolMember) {
        return idolService.createIdolMember(id, idolMember);
    }

}
