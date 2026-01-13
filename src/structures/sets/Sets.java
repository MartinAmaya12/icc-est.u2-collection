package structures.sets;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
import models.Person;
public class Sets {
    public Set<String> construirHashSet(){
        Set<String> hashSet = new HashSet<>(); 
        hashSet.add("A");
        hashSet.add("B");
        hashSet.add("C");
        hashSet.add("D");
        hashSet.add("E");
        return hashSet;
    }

    public Set<String> contruirLinkedHashSet(){
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("A");
        linkedHashSet.add("B");
        linkedHashSet.add("C");
        linkedHashSet.add("D");
        linkedHashSet.add("E");
        return linkedHashSet;
    }

    public Set<String> construirTreSet(){
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("D");
        treeSet.add("A");
        treeSet.add("A");
        treeSet.add("O");
        treeSet.add("A");

        return treeSet;
    }

    public Set<String> construirTreeSetComparador(){
        Set<String> treeSetComparador = new TreeSet<>();
        treeSetComparador.add("D");
        treeSetComparador.add("A");
        treeSetComparador.add("A");
        treeSetComparador.add("E");
        treeSetComparador.add("I");
        treeSetComparador.add("O");
        System.out.println("a");
        return treeSetComparador;
    }

    public Set<Person> construirTreeSetPerson(){
        Set<Person> treeSetPerson = new TreeSet<>((p1,p2) -> {
            return p1.getName().compareTo(p2.getName());
            
        });
        treeSetPerson.add(new Person("Carlos", 23));
        treeSetPerson.add(new Person("Ana", 30));
        treeSetPerson.add(new Person("Luis", 18));
        treeSetPerson.add(new Person("Ana", 20));
        return treeSetPerson;

    }
}
