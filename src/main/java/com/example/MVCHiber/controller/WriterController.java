package com.example.MVCHiber.controller;

import com.example.MVCHiber.model.Writer;
import com.example.MVCHiber.service.WriterService;

public class WriterController {
    private final WriterService writerService;

    public WriterController(WriterService service) {
        this.writerService = service;
    }

    public void createWriter() {
        Writer writer = writerService.createWriter("Ivan", "Petrov");
        System.out.println(writer.getFirstName() + " " + writer.getLastName() + " создан");
    }

    public void getWriter() {
        Writer writer = writerService.getWriterById(1L);
        if (writer != null) {
            System.out.println(writer.getFirstName() + " " + writer.getLastName() + " найден");
        } else {
            System.out.println("Writer не найден");
        }
    }

    public void updateWriter() {
        writerService.updateWriter(1L, "Joshua", "Lievo");
        System.out.println("Writer обновлен");
    }

    public void deleteWriter() {
        writerService.deleteWriter(1L);
        System.out.println("Writer удален");
    }
}
