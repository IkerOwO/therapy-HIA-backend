package com.iker.therapyhiabackend.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * User entity
 */
@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


}
