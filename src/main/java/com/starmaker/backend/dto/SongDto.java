package com.starmaker.backend.dto;

import com.starmaker.backend.entity.Album;
import com.starmaker.backend.entity.IdolMember;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class SongDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String songName;

    @JoinColumn(nullable = false)
    private Album songInAlbum;

    @Column(nullable = false)
    private boolean isTitle;

    private LocalDateTime length;

    private List<IdolMember> songIdolMember;
}
