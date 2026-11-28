package com.starmaker.backend.entity;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String nickname;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String phoneNumber;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<Fans> fanMember;

    private LocalDate birthday;

    @PositiveOrZero
    @Column(nullable = false)
    private Long point = 0L;

    @Column(nullable = false)
    private int level = 1;

}
