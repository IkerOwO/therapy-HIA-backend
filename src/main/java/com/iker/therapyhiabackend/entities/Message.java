package com.iker.therapyhiabackend.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Message entity
 */
@Entity
@Table(name = "messages")
@Getter
@Setter
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_message;
    @Column(columnDefinition = "TEXT")
    private String message;
    private LocalDate date_of_message;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_convo")
    private Convo convo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_user")
    private User sender;

    public Message() { }

    public Message(String message, User sender) {
        this.message = message;
        this.sender = sender;
        this.date_of_message = LocalDate.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Message other)) return false;
        return id_message != null && id_message.equals(other.id_message);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
