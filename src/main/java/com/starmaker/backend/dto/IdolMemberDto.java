package com.starmaker.backend.dto;

import com.starmaker.backend.entity.IdolMemberShip;
import com.starmaker.backend.entity.Song;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class IdolMemberDto extends IdolDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String nationality;

    private LocalDate birthday;

    private List<IdolMemberShip> groupMemberShips;

    private List<Song> sungSongs;
}
