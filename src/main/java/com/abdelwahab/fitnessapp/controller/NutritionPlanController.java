package com.abdelwahab.fitnessapp.controller;

import com.abdelwahab.fitnessapp.models.nutritionPlanModels.GlobalNutritionPlanModel;
import com.abdelwahab.fitnessapp.services.servicesInterface.nutritionPlanInterface.NutritionPlanInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/MyFitness/NutritionPlan")
public class NutritionPlanController {
    private final NutritionPlanInterface nutritionPlanInterface;

    @Autowired
    public NutritionPlanController(NutritionPlanInterface nutritionPlanInterface) {
        this.nutritionPlanInterface = nutritionPlanInterface;
    }

    @GetMapping("/GetNutritionPlans")
    public ResponseEntity<GlobalNutritionPlanModel> getNutritionPlans() {
        return ResponseEntity.status(200).body(new GlobalNutritionPlanModel());
    }
}
