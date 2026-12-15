package com.iker.therapyhiabackend.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Conversation Entity
 */
@Entity
@Table(name = "convos")
@Getter
@Setter
public class Convo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_convo;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "convo_user",
            joinColumns = @JoinColumn(name = "id_convo"),
            inverseJoinColumns = @JoinColumn(name = "id_user")
    )
    private Set<User> users = new HashSet<>();

    // Los mensajes no existen fuera de su conversación: cascade + orphanRemoval tienen sentido aquí
    @OneToMany(mappedBy = "convo", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("date_of_message ASC")
    private List<Message> messages = new ArrayList<>();

    public Convo() { }

    public Convo(Set<User> users) {
        users.forEach(this::addUser);
    }

    // Helpers para mantener sincronizados ambos lados
    public void addUser(User user) {
        users.add(user);
        user.getConvos().add(this);
    }

    public void removeUser(User user) {
        users.remove(user);
        user.getConvos().remove(this);
    }

    public void addMessage(Message message) {
        messages.add(message);
        message.setConvo(this);
    }

    public void removeMessage(Message message) {
        messages.remove(message);
        message.setConvo(null);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Convo other)) return false;
        return id_convo != null && id_convo.equals(other.id_convo);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
