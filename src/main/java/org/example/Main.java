package org.example;
import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        // Створюємо екземпляр Person
        Person person1 = new Person("Sofiia", "Liubarska", 19);
        System.out.println("Початковий об'єкт: " + person1);
        // Конвертуємо у JSON
        Gson gson = new Gson();
        String json = gson.toJson(person1);
        System.out.println("JSON: " + json);
        // Конвертуємо назад в об'єкт
        Person personFromJson = gson.fromJson(json, Person.class);
        System.out.println("Об'єкт після десеріалізації: " + personFromJson);
        // Перевіряємо equals
        boolean isEqual = person1.equals(personFromJson);
        System.out.println("Рівність початкового і десеріалізованого об'єктів: " + isEqual);
    }
}