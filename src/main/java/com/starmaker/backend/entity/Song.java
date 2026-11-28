package com.starmaker.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Entity
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String songName;

    @JoinColumn(nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Album songInAlbum;

    @Column(nullable = false)
    private boolean isTitle;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<IdolMember> songIdolMember;

}