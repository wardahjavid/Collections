package com.pluralsight;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== FixedList DEMO ===");

        FixedList<Integer> numbers = new FixedList<>(3);
        numbers.add(10);
        numbers.add(3);
        numbers.add(92);
        numbers.add(43);

        System.out.println("\nNumbers count: " + numbers.getItems().size());
        System.out.println("Numbers: " + numbers.getItems());
        System.out.println("------------------------------------------------");

        FixedList<LocalDate> dates = new FixedList<>(2);
        dates.add(LocalDate.now());
        dates.add(LocalDate.now());
        dates.add(LocalDate.now()); // should fail

        System.out.println("\n Dates count: " + dates.getItems().size());
        System.out.println("Dates: " + dates.getItems());
        System.out.println("------------------------------------------------");
    }
}


