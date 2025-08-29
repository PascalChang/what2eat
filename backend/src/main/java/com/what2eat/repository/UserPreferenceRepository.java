package com.what2eat.repository;

import com.what2eat.entity.UserPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {
    
    Optional<UserPreference> findByUserId(String userId);
    
    void deleteByUserId(String userId);
    
    boolean existsByUserId(String userId);
}