package com.example;

import java.time.LocalDate;

public class SalesLeadTracker {

    public static void main(String[] args) {

        var person1 = new Person("Tracy", null,
                "Westbay", LocalDate.of(1985,1,1),
                "tracy@example.com",null);
        var person1WithBuilder = new Person.PersonBuilder("Tracy", "Westbay")
                .dateOfBirth(LocalDate.of(1985,1,1))
                .emailAddress("tracy@example.com").build();

        addPersonToLeadTracker(person1);
        addPersonToLeadTracker(person1WithBuilder);

        var person2 = new Person("Jerome", "Henry",
                "Donaldson", null,
                null, "123456789");
        var person2WithBuilder = new Person.PersonBuilder("Jerome", "Donaldson")
                .middleName("Henry").phoneNumber("123456789")
                        .build();

        addPersonToLeadTracker(person2);
        addPersonToLeadTracker(person2WithBuilder);
    }

    private static void addPersonToLeadTracker(Person person) {
        System.out.println("A new lead was added to the lead tracker: \n" + person);
    }

}
