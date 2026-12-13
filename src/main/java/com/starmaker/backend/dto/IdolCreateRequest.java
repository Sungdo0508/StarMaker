package com.starmaker.backend.dto;

import com.starmaker.backend.entity.Idol;
import lombok.*;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDate;

@Getter
@Builder
@Jacksonized
public class IdolCreateRequest {
    private Long id;
    private String name;
    private String engName;
    private String groupType;
    private String sex;
    private LocalDate debut;
    private String fandomName;

    public Idol toEntity() {
        return new Idol(null, name, engName, groupType, sex, debut, fandomName);
    }
}
