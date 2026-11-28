package com.starmaker.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class IdolMember {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(nullable = false)
    private Long id;
    
    @Column(nullable = false)
    private String name;

    private String realName;
    
    @Column(nullable = false)
    private String nationality;
    
    @Column(nullable = false)
    private LocalDate birthday;
    
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "groupMember")
    private List<IdolMemberShip> groupMemberShips;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "songIdolMember")
    private List<Song> sungSongs;
}