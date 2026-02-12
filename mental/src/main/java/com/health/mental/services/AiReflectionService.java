package com.health.mental.services;

import com.health.mental.entity.AiReflection;
import java.util.List;

public interface AiReflectionService
{
    public void addDetails(AiReflection ar);

    public List<AiReflection> getLast10ForUser(String userId);

    public List<AiReflection> getLast2ForUser(String userId);

    public List<String> getEmotionsList(String userId);
}
