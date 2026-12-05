package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Minimal service for trainers. Its main job is to give us Trainer objects
 * for the inheritance / polymorphism demo in the menu.
 */
public class TrainerService {

    private final List<Trainer> trainers = new ArrayList<>();

    public Trainer addTrainer(String firstName, String lastName, String email, String expertise)
            throws InvalidInputException {
        Trainer trainer = new Trainer(IdGenerator.getNextTrainerId(),
                InputValidator.requireNonBlank(firstName, "First name"),
                InputValidator.requireNonBlank(lastName, "Last name"),
                email,
                InputValidator.requireNonBlank(expertise, "Expertise"));
        trainers.add(trainer);
        return trainer;
    }

    public List<Trainer> listTrainers() {
        return new ArrayList<>(trainers);
    }
}
