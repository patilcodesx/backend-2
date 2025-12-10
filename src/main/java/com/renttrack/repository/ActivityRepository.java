package com.renttrack.repository;

import com.renttrack.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, String> {
    List<Activity> findTop10ByOrderByCreatedAtDesc();
    List<Activity> findByUserIdOrderByCreatedAtDesc(String userId);
}