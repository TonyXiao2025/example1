package newtimes;

import com.google.gson.Gson;

public class App {
    public static void main(String[] args) {
        Gson gson = new Gson();
        Person person = new Person("Alice", 25);

        // 对象转 JSON
        String json = gson.toJson(person);
        System.out.println("JSON:111 " + json);

        // JSON 转对象
        Person p2 = gson.fromJson(json, Person.class);
        System.out.println("Name: " + p2.name + ", Age: " + p2.age);
    }

    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }
}
