package com.pluralsight.streams;

import java.util.*;
import java.util.stream.Collectors;

public class Program {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // make a list of people
        List<Person> people = Arrays.asList(
                new Person("Garlic", "Fanuel", 22),
                new Person("Olive", "Jones", 30),
                new Person("Denya", "Hamarko", 19),
                new Person("Bratan", "Dark", 42),
                new Person("Sweta", "Bright", 27),
                new Person("Marlon", "Chernovsky", 36),
                new Person("Dude", "Lazy", 22),
                new Person("Tomato", "Rotten", 28),
                new Person("Banana", "Fresh", 40),
                new Person("Chocolate", "Melted", 33)
        );

        // ask user for a name
        System.out.print("Enter a name to search (first or last): ");
        String search = input.nextLine().trim().toLowerCase();

        // find matches using stream + lambda
        List<Person> matches = people.stream()
                .filter(p -> p.firstName.toLowerCase().equals(search)
                        || p.lastName.toLowerCase().equals(search))
                .collect(Collectors.toList());

        // show results
        if (matches.isEmpty()) {
            System.out.println("No people found.");
        } else {
            System.out.println("People found:");
            matches.forEach(p ->
                    System.out.println(p.firstName + " " + p.lastName + " (" + p.age + ")"));
        }

        // average, oldest, youngest using lambdas
        double average = people.stream()
                .mapToInt(p -> p.age)
                .average()
                .orElse(0);

        int oldest = people.stream()
                .mapToInt(p -> p.age)
                .max()
                .orElse(0);

        int youngest = people.stream()
                .mapToInt(p -> p.age)
                .min()
                .orElse(0);

        System.out.println("\nAverage age: " + average);
        System.out.println("Oldest age: " + oldest);
        System.out.println("Youngest age: " + youngest);
    }
}