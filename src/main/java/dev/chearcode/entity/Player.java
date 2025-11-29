package dev.chearcode.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "players", indexes = {
        @Index(name = "uq_players_name", columnList = "name", unique = true)
})
public class Player {
    private static final int MAX_NAME_LENGTH = 120;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false)
    private Long id;

    @Column(nullable = false, length = MAX_NAME_LENGTH, updatable = false)
    private String name;

    protected Player() {
    }

    public Player(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Player player = (Player) object;
        return Objects.equals(id, player.id) && Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
