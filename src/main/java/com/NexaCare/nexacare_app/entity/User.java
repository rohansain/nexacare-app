package com.NexaCare.nexacare_app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(length = 10)
    private String phone;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public enum Role {
        PATIENT,
        PROVIDER_ADMIN,
        SUPER_ADMIN
    }

    //relationship with provider oneToMany
    @OneToMany(mappedBy = "ownerUser")
    private List<Provider> providers = new ArrayList<>();

    //relationship with appointment
    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointments = new ArrayList<>();
}
