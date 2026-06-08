package com.example.BuildEase.BuildEaseApp.entity;

import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String feedbackText;

    @CreationTimestamp
    private LocalDateTime feedbackDate;

    @ManyToOne
    @JoinColumn(name = "materialId")
    private Material material;

    @Enumerated(EnumType.STRING)
    private Category category;
}
