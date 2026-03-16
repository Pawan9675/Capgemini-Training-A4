package com.example.trainingapi.controller;

import com.example.trainingapi.entity.Training;
import com.example.trainingapi.service.TrainingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trainings")
public class TrainingController {

    private final TrainingService service;

    public TrainingController(TrainingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Training> getTrainings(){

        return service.getCurrentAndUpcomingTrainings();
    }

    @GetMapping(params = "name")
    public List<Training> searchTrainings(@RequestParam String name){

        return service.searchCurrentAndUpcoming(name);
    }

    @GetMapping("/upcoming")
    public List<Training> upcomingTrainings(@RequestParam String name){

        return service.searchUpcoming(name);
    }
}