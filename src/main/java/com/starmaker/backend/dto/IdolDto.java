package com.starmaker.backend.dto;

import com.starmaker.backend.entity.Album;
import com.starmaker.backend.entity.Idol;
import com.starmaker.backend.entity.IdolMemberShip;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Getter
@Builder

public class IdolDto {

    private Long id;

    private String name;

    private String engName;

    private String groupType;

    private String sex;

    private LocalDate debut;

    private List<IdolMemberShip> idolGroupMember;

    private List<Album> album;

    private String fandomName;

    public static IdolDto fromEntity(Idol idol) {
        return IdolDto.builder()
                .id(idol.getId()).name(idol.getName()).engName(idol.getEngName()).groupType(idol.getGroupType()).sex(idol.getSex()).debut(idol.getDebut()).idolGroupMember(idol.getIdolGroupMember()).album(idol.getAlbum()).fandomName(idol.getFandomName()).build();
    }
}

