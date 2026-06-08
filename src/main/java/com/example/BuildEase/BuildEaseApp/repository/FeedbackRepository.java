package com.example.BuildEase.BuildEaseApp.repository;

import com.example.BuildEase.BuildEaseApp.entity.Feedback;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    @Query("SELECT f FROM Feedback f WHERE f.material.materialId = :materialId")
    List<Feedback> findByMaterialId(@Param("materialId") Long materialId);

    List<Feedback> findByCategory(Category category);
}
