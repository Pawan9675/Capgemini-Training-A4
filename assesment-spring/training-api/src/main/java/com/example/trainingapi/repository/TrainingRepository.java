package com.example.trainingapi.repository;

import com.example.trainingapi.entity.Training;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TrainingRepository extends JpaRepository<Training,Long> {

    List<Training> findByTopicContainingIgnoreCase(String topic);

}