package com.health.mental.services;

import com.health.mental.entity.AiReflection;
import com.health.mental.entity.JournalEntries;
import com.health.mental.repo.JournalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JournalServiceImpl implements JournalService
{
    @Autowired
    private JournalRepo jr;

    @Override
    public void addContent(JournalEntries je)
    {
        jr.save(je);
    }
}
