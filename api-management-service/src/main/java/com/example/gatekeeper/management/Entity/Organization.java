package com.example.gatekeeper.management.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "organizations")
@Getter
@Setter
@NoArgsConstructor
public class Organization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String slug;

    @Enumerated(EnumType.STRING)
    private OrganizationStatus  status;

    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private LocalDateTime deleted_at;


    public LocalDateTime getCreatedAt() {
        return created_at;
    }

    public LocalDateTime getUpdatedAt() {
        return updated_at;
    }

    public void setCreatedAt(LocalDateTime now) {
        this.created_at = now;
    }

    public void setUpdatedAt(LocalDateTime now) {
        this.updated_at = now;
    }

    public void setDeletedAt(LocalDateTime now) {
        this.deleted_at = now;
    }
}
