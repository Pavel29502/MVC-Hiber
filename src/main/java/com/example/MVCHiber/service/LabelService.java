package com.example.MVCHiber.service;

import com.example.MVCHiber.Repository.LabelRepository;
import com.example.MVCHiber.model.Label;
import java.util.List;

public class LabelService {
    private final LabelRepository labelRepository;

    public LabelService(LabelRepository repository) {
        this.labelRepository = repository;
    }

    public Label createLabel(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Label не должен быть пустым");
        }
        Label label = new Label(name.trim());
        labelRepository.save(label);
        System.out.println(name + " Label создан");
        return label;
    }

    public Label getLabelById(Long id) {
        Label label = labelRepository.findById(id);
        if (label == null) {
            System.out.println(id + " Label не найден");
        } else {
            System.out.println(label.getName() + " найден");
        }
        return label;
    }

    public List<Label> getAllLabels() {
        List<Label> labels = labelRepository.findAll();
        System.out.println("Список лэйблов " + labels.size());
        return labels;
        }

        public Label updateLabel(Long id, String newName) {
        Label label = labelRepository.findById(id);
        if (label != null) {
            label.setName(newName.trim());
            labelRepository.update(label);
            System.out.println(label.getName() + " Label обновлен");
        } else {
            System.out.println(id + " Такой Label не найден");
        }
        return label;
        }

        public void deleteLabel(Long id) {
        Label label = labelRepository.findById(id);
        if (label != null) {
            labelRepository.delete(id);
            System.out.println(label.getName() + " Label удален");
        } else {
            System.out.println(id + " Label не найден для удаления");
        }
        }
    }





