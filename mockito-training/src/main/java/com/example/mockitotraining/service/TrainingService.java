package com.example.mockitotraining.service;

import com.example.mockitotraining.model.Training;

import java.util.List;

public interface TrainingService {
    List<Training> findByTopic(String topic);
    Training findById(int trainingId);
    Training addTraining(Training training);
    Training updateTraining(Training training);
    boolean deleteTraining(int trainingId);
}
