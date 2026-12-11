package com.starmaker.backend.dto;

import com.starmaker.backend.entity.Fans;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Builder
public class MemberDto {

    private Long id;

    private String name;

    private String email;

    private String password;

    private String nickname;

    private String address;

    private String role;

    private List<Fans> fanMember;

    private String phoneNumber;

    private LocalDate birthday;

    private Long point;

    private int level;
}
