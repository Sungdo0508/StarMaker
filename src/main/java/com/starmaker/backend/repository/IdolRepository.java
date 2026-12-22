package com.starmaker.backend.repository;

import com.starmaker.backend.entity.Idol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IdolRepository extends JpaRepository<Idol, Long> {

    boolean existsByName(String name);

    Optional<Idol> findByName(String name);

    Optional<Idol> findByEngName(String engName);
}
