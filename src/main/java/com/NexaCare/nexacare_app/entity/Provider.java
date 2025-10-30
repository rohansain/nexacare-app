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
@Data
@Table(name = "providers")
@AllArgsConstructor
@NoArgsConstructor
public class Provider {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    public enum ProviderType {
        ORGANIZATION,
        INDEPENDENT
    }

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ProviderType type = ProviderType.ORGANIZATION;

    private String address;
    private String city;
    private String contactInfo;
    private String imageUrl;

    private Boolean verified;
    private Double commissionPct;



    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    //relationship with user
    @ManyToOne(optional = false)
    @JoinColumn(name = "owner_user_id")
    private User ownerUser;

    //relationship with doctors
    @OneToMany(mappedBy = "provider")
    private List<Doctor> doctors = new ArrayList<>();

    //relationship with appointment
    @OneToMany(mappedBy = "provider")
    private List<Appointment> appointments = new ArrayList<>();
}
