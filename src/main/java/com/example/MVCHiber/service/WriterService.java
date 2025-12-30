package com.example.MVCHiber.service;

import com.example.MVCHiber.Repository.WriterRepository;
import com.example.MVCHiber.model.Writer;
import java.util.List;

public class WriterService {

    private final WriterRepository writerRepository;

    public WriterService(WriterRepository repo) {
        this.writerRepository = repo;
    }
    public Writer createWriter(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя Writer не должно быть пустым");
        }
        Writer writer = new Writer(firstName.trim(), lastName.trim());
        writerRepository.save(writer);
        System.out.println("Writer создан " + writer.getFirstName());
        return writer;
    }

    public Writer getWriterById(Long id) {
        Writer writer = writerRepository.findById(id);
        if (writer == null) {
            System.out.println(id + " Writer не найден");
            return null;
        }
        System.out.println(id + " Writer найден");
        return writer;
    }

    public List<Writer> getAllWriters() {
        return writerRepository.findAll();
    }

    public Writer updateWriter(Long id, String firstName, String lastName) {
        Writer writer = writerRepository.findById(id);
        if (writer != null) {
            writer.setFirstName(firstName);
            writer.setLastName(lastName);
            writerRepository.update(writer);
            System.out.println(writer.getId() + " Writer обновлен");
        } else {
            System.out.println(id + " Writer не найден");
        }
        return writer;
    }

    public void deleteWriter(Long id) {
        Writer writer = writerRepository.findById(id);
        if (writer != null) {
            writerRepository.delete(id);
            System.out.println(writer.getId() + " Writer удален");
        }
    }
}
