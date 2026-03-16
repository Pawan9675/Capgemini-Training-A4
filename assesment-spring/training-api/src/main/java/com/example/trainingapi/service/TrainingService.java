package com.example.trainingapi.service;

import com.example.trainingapi.entity.Training;
import com.example.trainingapi.repository.TrainingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrainingService {

    private final TrainingRepository repository;

    public TrainingService(TrainingRepository repository) {
        this.repository = repository;
    }

    public List<Training> getCurrentAndUpcomingTrainings(){

        LocalDate today = LocalDate.now();

        return repository.findAll()
                .stream()
                .filter(t -> !t.getEndDate().isBefore(today))
                .collect(Collectors.toList());
    }

    public List<Training> searchCurrentAndUpcoming(String topic){

        LocalDate today = LocalDate.now();

        return repository.findByTopicContainingIgnoreCase(topic)
                .stream()
                .filter(t -> !t.getEndDate().isBefore(today))
                .collect(Collectors.toList());
    }

    public List<Training> searchUpcoming(String topic){

        LocalDate today = LocalDate.now();

        return repository.findByTopicContainingIgnoreCase(topic)
                .stream()
                .filter(t -> t.getStartDate().isAfter(today))
                .collect(Collectors.toList());
    }
}