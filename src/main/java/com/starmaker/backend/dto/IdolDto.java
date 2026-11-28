package com.starmaker.backend.dto;

import com.starmaker.backend.entity.Album;
import com.starmaker.backend.entity.Fans;
import com.starmaker.backend.entity.IdolMember;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class IdolDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String groupType;

    private String sex;

    private LocalDate debut;

    private List<IdolMember> IdolGroupMember;

    private List<Album> album;

    private Fans fandom;
}
