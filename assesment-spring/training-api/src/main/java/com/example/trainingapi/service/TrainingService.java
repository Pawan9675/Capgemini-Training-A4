package com.example.trainingapi.service;

import com.example.trainingapi.entity.Training;
import com.example.trainingapi.repository.TrainingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrainingService {

    private static final Logger logger = LoggerFactory.getLogger(TrainingService.class);

    private final TrainingRepository repository;

    public TrainingService(TrainingRepository repository) {
        this.repository = repository;
    }

    public List<Training> getCurrentAndUpcomingTrainings(){

        logger.info("Getting current and upcoming trainings");

        LocalDate today = LocalDate.now();

        List<Training> list = repository.findAll()
                .stream()
                .filter(t -> !t.getEndDate().isBefore(today))
                .collect(Collectors.toList());

        logger.debug("Filtered trainings count: {}", list.size());

        return list;
    }

    public List<Training> searchCurrentAndUpcoming(String topic){

        logger.info("Searching trainings with topic: {}", topic);

        LocalDate today = LocalDate.now();

        return repository.findByTopicContainingIgnoreCase(topic)
                .stream()
                .filter(t -> !t.getEndDate().isBefore(today))
                .collect(Collectors.toList());
    }

    public List<Training> searchUpcoming(String topic){

        logger.info("Searching upcoming trainings with topic: {}", topic);

        LocalDate today = LocalDate.now();

        return repository.findByTopicContainingIgnoreCase(topic)
                .stream()
                .filter(t -> t.getStartDate().isAfter(today))
                .collect(Collectors.toList());
    }
}