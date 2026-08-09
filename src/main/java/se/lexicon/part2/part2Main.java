package se.lexicon.part2;

import se.lexicon.part1.Person;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class part2Main {
    void main() {
        List<Person> people = List.of(
                new Person("Amina", 22, "Stockholm", true),
                new Person("Erik", 17, "Uppsala", true),
                new Person("Noah", 34, "Stockholm", false),
                new Person("Sara", 29, "Gothenburg", true),
                new Person("Lina", 41, "Malmö", false),
                new Person("Omar", 19, "Stockholm", true)
        );

        // Filter all active people
        List<Person> activePeople = people.stream().filter(Person::isActive).toList();

        // Map all names
        List<String> allNames = people.stream().map(Person::getName).toList();

        // Count adults
        long adultCount = people.stream().filter(person -> person.getAge() >= 18 ).count();

        // Sort people by age
        List<Person> sortedByAge = people.stream().sorted(Comparator.comparing(Person::getAge)).toList();

        // Find first active person in Stockholm
        Optional<Person> firstPersonInStockholm = people.stream().filter(Person::isActive).filter(person -> person.getCity().equals("Stockholm")).findFirst();

        // Multiple filters
        // Active adults
        List<Person> activeAdults = people.stream().filter(Person::isActive).filter(person -> person.getAge() >= 18).toList();

        // Inactive people older than 30
        List<Person> inactiveOlderThan30 = people.stream().filter(person -> !person.isActive()).filter(person -> person.getAge() > 30).toList();

        // Sorted list of unique cities
        List<String> uniqueCities = people.stream().map(Person::getCity).distinct().sorted().toList();

        // Sorted list of unique first letters of names
        List<String> uniqueFirstLetters = people.stream().map(person -> person.getName().substring(0,1)).distinct().sorted().toList();

        // Mapping and formatting
        // "Name (age) - city"
        List<String> formattedInformation = people.stream().map(person -> person.getName() + " (age: " + person.getAge() + ") - " + person.getCity()).toList();

        // Email list: "name.toLowercase() + @example.com"
        List<String> emails = people.stream().map(person -> person.getName().toLowerCase() + "@example.com").toList();

        IO.println("Active people: " + activePeople);
        IO.println("All names: " + allNames);
        IO.println("Adult count: " + adultCount);
        IO.println("Sorted by age: " + sortedByAge);
        IO.println("First person in Stockholm: " + firstPersonInStockholm);
        IO.println("Active adults: " + activeAdults);
        IO.println("Inactive and older than 30: " + inactiveOlderThan30);
        IO.println("Unique cities: " + uniqueCities);
        IO.println("Unique first letters in names: " + uniqueFirstLetters);
        IO.println("Formatted information: " + formattedInformation);
        IO.println("Emails: " + emails);

    }
}
