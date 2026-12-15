package com.iker.therapyhiabackend.repositories;

import com.iker.therapyhiabackend.entities.Convo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConvoRepository extends JpaRepository<Convo, Long> {
}
