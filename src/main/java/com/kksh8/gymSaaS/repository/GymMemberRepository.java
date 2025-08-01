package com.kksh8.gymSaaS.repository;

import com.kksh8.gymSaaS.entity.GymMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface GymMemberRepository extends JpaRepository<GymMember,Long> {
    Optional<GymMember> findById(UUID id);
}
