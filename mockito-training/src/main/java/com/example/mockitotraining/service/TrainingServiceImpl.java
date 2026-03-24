package com.example.mockitotraining.service;

import com.example.mockitotraining.model.Training;
import com.example.mockitotraining.service.TrainingService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingServiceImpl implements TrainingService {

    @Override
    public List<Training> findByTopic(String topic) {
        return null;
    }

    @Override
    public Training findById(int trainingId) {
        return null;
    }

    @Override
    public Training addTraining(Training training) {
        return null;
    }

    @Override
    public Training updateTraining(Training training) {
        return null;
    }

    @Override
    public boolean deleteTraining(int trainingId) {
        return false;
    }
}
