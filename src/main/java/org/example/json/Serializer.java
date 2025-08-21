package org.example.json;

import org.example.model.Student;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.File;
import java.io.IOException;

public class Serializer {

    private static final String DEFAULT_FILENAME = "student.json";
    private final ObjectMapper objectMapper;

    public Serializer() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public void serializeStudent(Student student) {
        serializeStudent(student, DEFAULT_FILENAME);
    }

    public void serializeStudent(Student student, String filename) {
        try {
            objectMapper.writeValue(new File(filename), student);
            System.out.println("Объект сериализован в JSON файл: " + filename);
            System.out.println("Сохранённые данные: " + student);

            System.out.println("\nСодержимое JSON файла:");
            String jsonContent = objectMapper.writeValueAsString(student);
            System.out.println(jsonContent);

        } catch (IOException e) {
            System.err.println("Ошибка при сериализации в JSON: " + e.getMessage());
        }
    }
}