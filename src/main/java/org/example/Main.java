package org.example;

import org.example.json.*;
import org.example.model.Student;

public class Main {
    public static void main(String[] args) {
        Serializer serializer = new Serializer();
        Deserializer deserializer = new Deserializer();

        Student student = new Student("Иван Иванов", 20, 4.5);

        System.out.println("Создан объект: " + student);
        System.out.println();

        System.out.println("Сериализация в JSON файл:");
        serializer.serializeStudent(student);
        System.out.println();

        System.out.println("Десериализации из JSON файла:");
        Student deserializedStudent = deserializer.deserializeStudent();
        System.out.println("Десериализованный объект: " + deserializedStudent);
    }
}