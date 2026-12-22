package com.starmaker.backend.controller;


import com.starmaker.backend.dto.IdolCreateRequest;
import com.starmaker.backend.dto.IdolDto;
import com.starmaker.backend.entity.IdolMember;
import com.starmaker.backend.service.IdolService;
import com.starmaker.backend.service.MainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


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

    @GetMapping("/{engName}")
    public IdolDto showIdolSite(@PathVariable("engName") String engName) {
        return mainService.showIdol(engName);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<IdolDto> updateIdolInfo(@RequestBody IdolCreateRequest request, @PathVariable("id") Long id) {
        IdolDto updated = idolService.updateIdol(request, id);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{engName}/{id}")
    public String createIdolMember(@PathVariable String engName, @PathVariable Long id, @RequestBody IdolMember idolMember) {
        return idolService.createIdolMember(id, idolMember);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<IdolDto> deleteIdolSite(@PathVariable("id") Long id) {
        return idolService.deleteIdol(id);
    }

}
