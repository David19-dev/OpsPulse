package com.opspulse.user.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/*
What this does: JPA maps the Java Role class to the existing roles table. 
The database remains responsible for generating the ID and creation timestamp. 
*/
@Entity
@Table(name = "roles")
public class Role {

    /* Role entity */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Role() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}