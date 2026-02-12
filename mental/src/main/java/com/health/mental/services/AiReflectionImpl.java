package com.health.mental.services;

import com.health.mental.entity.AiReflection;
import com.health.mental.repo.AiReflectionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class AiReflectionImpl implements AiReflectionService
{
    @Autowired
    private AiReflectionRepo aiRepo;

    @Override
    public void addDetails(AiReflection ar)
    {
        aiRepo.save(ar);
    }

    @Override
    public List<AiReflection> getLast10ForUser(String userId) {
        return aiRepo.findTop10ByUserIdOrderByCreatedAtDesc(userId);
    }

    @Override
    public List<AiReflection> getLast2ForUser(String userId)
    {
        return aiRepo.findTop2ByUserIdOrderByCreatedAtDesc(userId);
    }

    @Override
    public List<String> getEmotionsList(String userId)
    {
        LocalDate today= LocalDate.now();
        LocalDateTime start= today.atStartOfDay();
        LocalDateTime end= today.atTime(LocalTime.MAX);
        return aiRepo.findByTodayEmotions(userId, start, end);
    }
}
