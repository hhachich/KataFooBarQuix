package fr.open.KataFooBarQuix.controller;

import fr.open.KataFooBarQuix.service.TransformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransformationController {

    private final TransformationService transformationService;

    public TransformationController(TransformationService transformationService) {
        this.transformationService = transformationService;
    }

    // Endpoint pour la transformation d'un nombre
    @GetMapping("/transform/{number}")
    public String transformNumber(@PathVariable int number) {
        return transformationService.transform(number);
    }
}
