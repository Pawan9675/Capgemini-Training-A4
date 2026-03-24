package com.example.trainingapi.controller;

import com.example.trainingapi.entity.Training;
import com.example.trainingapi.service.TrainingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trainings")
public class TrainingController {

    private static final Logger logger = LoggerFactory.getLogger(TrainingController.class);

    private final TrainingService service;

    public TrainingController(TrainingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Training> getTrainings(){

        logger.info("Fetching all current and upcoming trainings");

        List<Training> list = service.getCurrentAndUpcomingTrainings();

        logger.debug("Number of trainings fetched: {}", list.size());

        return list;
    }

    @GetMapping(params = "name")
    public List<Training> searchTrainings(@RequestParam String name){

        logger.info("Searching trainings with keyword: {}", name);

        List<Training> list = service.searchCurrentAndUpcoming(name);

        if(list.isEmpty()){
            logger.warn("No trainings found for keyword: {}", name);
        }

        return list;
    }

    @GetMapping("/upcoming")
    public List<Training> upcomingTrainings(@RequestParam String name){

        logger.info("Fetching upcoming trainings for keyword: {}", name);

        return service.searchUpcoming(name);
    }
}