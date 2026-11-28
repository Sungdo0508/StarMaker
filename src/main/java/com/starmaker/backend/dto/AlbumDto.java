package com.starmaker.backend.dto;

import com.starmaker.backend.entity.Idol;
import com.starmaker.backend.entity.Song;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class AlbumDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Song title;

    private String description;

    private String image;

    private Idol idolAlbum;

    private List<Song> song;
}
