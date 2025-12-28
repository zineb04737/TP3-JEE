package EX1;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.Comparator;

public class TestSet {

    public static void main(String[] args) {

        // HashSet
        Set<Personne> hashSet = new HashSet<>();

        // TreeSet (tri par âge via Comparable)
        Set<Personne> treeSet = new TreeSet<>();

       
        Personne p1 = new Personne("Aymane", 30);
        Personne p2 = new Personne("Sara", 23);
        Personne p3 = new Personne("Ali", 27);
        Personne p4 = new Personne("Zineb", 35);
        Personne p5 = new Personne("Yassine", 25);

    
        hashSet.add(p1);
        hashSet.add(p2);
        hashSet.add(p3);
        hashSet.add(p4);
        hashSet.add(p5);

        treeSet.add(p1);
        treeSet.add(p2);
        treeSet.add(p3);
        treeSet.add(p4);
        treeSet.add(p5);

        // Affichage HashSet
        System.out.println("HashSet :");
        for (Personne p : hashSet) {
            System.out.println(p);
        }

        // Affichage TreeSet
        System.out.println("\nTreeSet (trié par âge) :");
        for (Personne p : treeSet) {
            System.out.println(p);
        }

        // TreeSet avec Comparator : nom décroissant
        Set<Personne> treeSetNomDesc = new TreeSet<>(
            (a, b) -> b.getNom().compareTo(a.getNom())
        );

        treeSetNomDesc.add(p1);
        treeSetNomDesc.add(p2);
        treeSetNomDesc.add(p3);
        treeSetNomDesc.add(p4);
        treeSetNomDesc.add(p5);

        System.out.println("\nTreeSet (trié par nom décroissant) :");
        for (Personne p : treeSetNomDesc) {
            System.out.println(p);
        }
    }
}

