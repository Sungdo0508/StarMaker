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
@Builder
public class AlbumDto {
    private Long id;

    private String name;

    private Song title;

    private String description;

    private String image;

    private Idol idolAlbum;

    private List<Song> song;
}
