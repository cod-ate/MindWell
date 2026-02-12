package com.health.mental.repo;

import com.health.mental.entity.AiReflection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AiReflectionRepo extends JpaRepository<AiReflection, Integer>
{
    List<AiReflection> findTop10ByUserIdOrderByCreatedAtDesc(String userId);

    List<AiReflection> findTop2ByUserIdOrderByCreatedAtDesc(String userId);

    @Query("""
           SELECT a.emotion
           FROM AiReflection a
           WHERE a.userId = :userId
           AND a.createdAt BETWEEN :start AND :end
           """)
    List<String> findByTodayEmotions(
            @Param("userId") String userId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}
