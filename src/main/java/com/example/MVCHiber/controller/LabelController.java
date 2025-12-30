package com.example.MVCHiber.controller;

import com.example.MVCHiber.model.Label;
import com.example.MVCHiber.service.LabelService;

public class LabelController {
    private final LabelService labelService;

    public LabelController(LabelService service) {
        this.labelService = service;
    }

    public void createLabel() {
        Label label = labelService.createLabel("Java");
        System.out.println(label.getName() + " Label создан");
    }

    public void getLabel() {
        Label label = labelService.getLabelById(2L);
        if (label != null) {
            System.out.println(label.getName() + " найден");
        }
    }

    public void updateLabel() {
        labelService.updateLabel(2L, "2c");
        System.out.println("Label обновлен");
    }

    public void deleteLabel() {
        labelService.deleteLabel(1L);
        System.out.println("Label удален");
    }
}
