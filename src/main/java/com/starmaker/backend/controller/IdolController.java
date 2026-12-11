package com.starmaker.backend.controller;


import com.starmaker.backend.dto.IdolCreateRequest;
import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.entity.IdolMember;
import com.starmaker.backend.service.IdolService;
import com.starmaker.backend.service.MainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @GetMapping
    public List<IdolDto> indexIdolSite(String name) {
        return idolService.indexIdol(name);
    }

    @GetMapping("/{engName}")
    public IdolDto showIdolSite(@PathVariable("engName") String engName) {
        return mainService.showIdol(engName);
    }

    @PatchMapping
    public ResponseEntity<IdolDto> updateIdolInfo(@PathVariable Long id, @RequestBody IdolCreateRequest idol) {
        IdolDto updated = idolService.updateIdol(id, idol);
        return (updated != null) ?
                ResponseEntity.status(HttpStatus.OK).body(updated) :
                ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @PostMapping("/{engName}/{id}")
    public String createIdolMember(@PathVariable String engName, @PathVariable Long id, @RequestBody IdolMember idolMember) {
        return idolService.createIdolMember(id, idolMember);
    }

}
