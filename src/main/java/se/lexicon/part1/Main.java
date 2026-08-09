package se.lexicon.part1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Main {
    void main() {
        List<Person> people = List.of(
                new Person("Amina", 22, "Stockholm", true),
                new Person("Erik", 17, "Uppsala", true),
                new Person("Noah", 34, "Stockholm", false),
                new Person("Sara", 29, "Gothenburg", true),
                new Person("Lina", 41, "Malmö", false),
                new Person("Omar", 19, "Stockholm", true)
        );

        // Write rules (lambdas) for: active, adult (age 18 or above), and lives in Stockholm.
        PersonRule active = person -> person.isActive(); // active Person
        PersonRule adult = person -> person.getAge() >= 18; // age is equal or bigger than 18
        PersonRule stockholm = person -> person.getCity().equals("Stockholm"); // city is Stockholm

        // Write a filterPeople method that uses PersonRule.
        IO.println("Active people: " + filterPeople(people, active));
        IO.println("Adult people: " + filterPeople(people, adult));
        IO.println("Stockholm people: " + filterPeople(people, stockholm));

        // Create PersonAction and write actions to print a name and to print: Send email to <name>.
        PersonAction printName = person -> IO.println(person.getName());
        PersonAction sendEmail = person -> IO.println("Send email to " + person.getName());

        List<Person> printAdultPeople = applyToMatching(people, adult, printName);
        List<Person> emailToActive = applyToMatching(people, active, sendEmail);

        // Combine rules
        PersonRule activeAndAdult = active.and(adult);
        PersonRule adultOrStockholm = adult.or(stockholm);
        PersonRule notActive = active.negate();

        IO.println("Active and adult: " + filterPeople(people, activeAndAdult));
        IO.println("Adult or Stockholm: " + filterPeople(people, adultOrStockholm));
        IO.println("Not active: " + filterPeople(people, notActive));

        // Predicates
        Predicate<Person> activePredicate = person -> person.isActive();
        Predicate<Person> adultPredicate = person -> person.getAge() >= 18;
        Predicate<Person> stockholmPredicate = person -> person.getCity().equals("Stockholm");

        Predicate<Person> activeAndAdultPredicate = activePredicate.and(adultPredicate);
        Predicate<Person> adultOrStockholmPredicate = adultPredicate.or(stockholmPredicate);
        Predicate<Person> notActivePredicate = activePredicate.negate();

        Consumer<Person> printNameConsumer = person -> System.out.println(person.getName());
        Consumer<Person> sendEmailConsumer = person -> System.out.println("Send email to " + person.getName());

        PersonProcessor processor = new PersonProcessor();

        System.out.println("--- With Predicates ---");
        List<Person> activeList = processor.findPeople(people, activePredicate);
        IO.println("Active and adult: " + activeList);

        List<Person> activeAdults = processor.findPeople(people, activeAndAdultPredicate);
        IO.println("Active and adult: " + activeAdults);

        IO.println("Print name of adults:");
        processor.applyToMatching(people, adultPredicate, printNameConsumer);

        IO.println("Send email to:");
        processor.applyToMatching(people, activePredicate, sendEmailConsumer);

    }

    private static List<Person> filterPeople(List<Person> people, PersonRule rule) {
        List<Person> result = new ArrayList<>();
        for (Person person : people) {
            if (rule.matches(person)) {
                result.add(person);
            }
        }
        return result;
    }

    private static List<Person> applyToMatching(List<Person> people, PersonRule rule, PersonAction action) {
        List<Person> updated = new ArrayList<>();
        for (Person person : people) {
            if (rule.matches(person)) {
                action.run(person);
                updated.add(person);
            }
        }
        return updated;
    }
}
