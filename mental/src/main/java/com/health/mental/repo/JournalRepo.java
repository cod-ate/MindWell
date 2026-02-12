package com.health.mental.repo;

import com.health.mental.entity.AiReflection;
import com.health.mental.entity.JournalEntries;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JournalRepo extends JpaRepository<JournalEntries, Integer>
{

}
