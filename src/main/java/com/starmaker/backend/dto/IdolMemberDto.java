package com.starmaker.backend.dto;

import com.starmaker.backend.entity.IdolMemberShip;
import com.starmaker.backend.entity.Song;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Builder

public class IdolMemberDto {

    private Long id;

    private String name;

    private String nationality;

    private LocalDate birthday;

    private List<IdolMemberShip> groupMemberShips;

    private List<Song> sungSongs;
}
