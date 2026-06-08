package com.example.BuildEase.BuildEaseApp.entity;

import com.example.BuildEase.BuildEaseApp.entity.enums.Status;
import com.example.BuildEase.BuildEaseApp.entity.enums.UrgencyLevel;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MaterialRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "materialId")
    private Material material;

    private Double quantity;

    @Enumerated(EnumType.STRING)
    private UrgencyLevel urgencyLevel;

    @CreationTimestamp
    private LocalDate requestDate;

    private String timeSlot;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String deliveryAddress;
    private String contactNumber;
    private String comments;
}
