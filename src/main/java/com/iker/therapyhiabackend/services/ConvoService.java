package com.iker.therapyhiabackend.services;

import com.iker.therapyhiabackend.entities.Convo;
import com.iker.therapyhiabackend.repositories.ConvoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConvoService {
    private final ConvoRepository repository;

    public ConvoService(ConvoRepository repository) {
        this.repository = repository;
    }

    public Convo getConvoById(Long id) {
        return repository.getById(id);
    }

    public List<Convo> getByUserId(Long userId) {
        return repository.getByUserId(userId);
    }

}
