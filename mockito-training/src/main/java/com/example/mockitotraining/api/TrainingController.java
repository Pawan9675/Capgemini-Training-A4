package com.example.mockitotraining.api;

import com.example.mockitotraining.model.Training;
import com.example.mockitotraining.service.TrainingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/training")
public class TrainingController {
    private TrainingService trainingService;

    @Autowired
    public TrainingController(TrainingService trainingService) {
        this.trainingService = trainingService;
    }

    @GetMapping("/{trainingId}")
    Training findById(@PathVariable("trainingId") int trainingId) {
        Training training = trainingService.findById(trainingId);
        return training;
    }
}
