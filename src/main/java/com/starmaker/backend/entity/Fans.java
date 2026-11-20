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
public class Fans extends Member {

    @JoinColumn(nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Idol fans;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "fanMember")
    private List<Member> fansList;
}