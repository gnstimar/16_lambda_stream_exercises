package se.lexicon.part1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class PersonProcessor {
/*    public List<Person> findPeople(List<Person> people, PersonRule rule) {
        List<Person> result = new ArrayList<>();
        for (Person person : people) {
            if (rule.matches(person)) {
                result.add(person);
            }
        }
        return result;
    }*/

    public List<Person> findPeople(List<Person> people, Predicate<Person> predicate) {
        return people.stream().filter(predicate).toList();
    }

/*    public void applyToMatching(List<Person> people, PersonRule rule, PersonAction action) {
        for (Person person : people) {
            if (rule.matches(person)) {
                action.run(person);
            }
        }
    }*/

    public void applyToMatching(List<Person> people, Predicate<Person> predicate, Consumer<Person> consumer) {
        people.stream().filter(predicate).forEach(consumer);
    }
}
