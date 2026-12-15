package com.iker.therapyhiabackend.repositories;

import com.iker.therapyhiabackend.entities.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
}
