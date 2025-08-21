package org.example.json;

import org.example.model.Student;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class Deserializer {

    private static final String DEFAULT_FILENAME = "student.json";
    private final ObjectMapper objectMapper;

    public Deserializer() {
        this.objectMapper = new ObjectMapper();
    }

    public Student deserializeStudent() {
        return deserializeStudent(DEFAULT_FILENAME);
    }

    public Student deserializeStudent(String filename) {
        try {
            Student student = objectMapper.readValue(new File(filename), Student.class);
            System.out.println("Объект десериализован из JSON файла: " + filename);
            return student;
        } catch (IOException e) {
            System.err.println("Ошибка при десериализации из JSON: " + e.getMessage());
            return null;
        }
    }
}