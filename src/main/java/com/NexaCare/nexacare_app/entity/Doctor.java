package com.NexaCare.nexacare_app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "doctors")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String specialization;

    private int slotDurationMinutes;
    private String workingHours;
    private String serviceModes;
    private String imageUrl;
    private Boolean isActive;

    @CreationTimestamp
    private LocalDateTime createdAt;

    //relation with Provider
    @ManyToOne(optional=false)
    @JoinColumn(name = "provider_id")
    private Provider provider;

    //relationship with appointment
    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments = new ArrayList<>();
}
