package me.hyomin.layered.h2;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface H2MemberRepository extends JpaRepository<H2Member, Long> {
    Optional<H2Member> findByName(String name);
}