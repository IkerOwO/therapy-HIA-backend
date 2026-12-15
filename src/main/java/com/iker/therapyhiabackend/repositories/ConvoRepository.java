package com.iker.therapyhiabackend.repositories;

import com.iker.therapyhiabackend.entities.Convo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ConvoRepository extends JpaRepository<Convo, Long> {
    //@Query("SELECT c FROM Convo c INNER JOIN User u ON u.id_user = c.users")
    List<Convo> getByUserId(Long userId);
}
