package com.starmaker.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;


@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Idol {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String groupType;
    
    @Column(nullable = false)
    private String sex;

    @OneToMany(mappedBy = "memberShip", fetch = FetchType.LAZY)
    private List<IdolMemberShip> idolGroupMember;
    
    @Column(nullable = false)
    private LocalDate debut;

    @OneToMany(mappedBy = "idolAlbum", fetch = FetchType.LAZY)
    private List<Album> album;

    @OneToMany(mappedBy = "fans", fetch = FetchType.LAZY)
    private List<Fans> fandom;
}
    