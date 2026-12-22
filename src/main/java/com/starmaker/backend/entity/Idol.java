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

    @Column(nullable = false, unique = true)
    private String engName;
    
    @Column(nullable = false)
    private String groupType;
    
    @Column(nullable = false)
    private String sex;

    @OneToMany(mappedBy = "memberShip", fetch = FetchType.LAZY)
    private List<IdolMemberShip> idolGroupMember  = new ArrayList<>();
    
    @Column(nullable = false)
    private LocalDate debut;

    @OneToMany(mappedBy = "idolAlbum", fetch = FetchType.LAZY)
    private List<Album> album = new ArrayList<>();

    @OneToMany(mappedBy = "fans", fetch = FetchType.LAZY)
    private List<Fans> fandom = new ArrayList<>();

    private String fandomName;

    public Idol(Long id, String name, String engName, String groupType, String sex, LocalDate debut, String fandomName) {
        this.id = id;
        this.name = name;
        this.engName = engName;
        this.groupType = groupType;
        this.sex = sex;
        this.debut = debut;
        this.fandomName = fandomName;
    }

    public void patch(String name,
                      String engName,
                      String groupType,
                      String sex,
                      LocalDate debut,
                      String fandomName) {
        if (name != null) {
            this.name = name;
        }
        if (engName != null) {
            this.engName = engName;
        }
        if (groupType != null) {
            this.groupType = groupType;
        }
        if (sex != null) {
            this.sex = sex;
        }
        if (debut != null) {
            this.debut = debut;
        }
        if (fandomName != null) {
            this.fandomName = fandomName;
        }
    }
}
    