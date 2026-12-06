package com.starmaker.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Idol {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;
    
    @Column(nullable = false)
    private String groupType;
    
    @Column(nullable = false)
    private String sex;

    @OneToMany(mappedBy = "memberShip", fetch = FetchType.LAZY)
    private List<IdolMemberShip> idolGroupMember  = new ArrayList<>();;
    
    @Column(nullable = false)
    private LocalDate debut;

    @OneToMany(mappedBy = "idolAlbum", fetch = FetchType.LAZY)
    private List<Album> album;

    @OneToMany(mappedBy = "fans", fetch = FetchType.LAZY)
    private List<Fans> fandom;

    private String fandomName;

    public Idol(Long id, String name, String groupType, String sex, LocalDate debut, String fandomName) {
        this.id = id;
        this.name = name;
        this.groupType = groupType;
        this.sex = sex;
        this.debut = debut;
        this.fandomName = fandomName;
    }
}
    