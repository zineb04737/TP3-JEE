package EX1;

import java.util.ArrayList;
import java.util.Collections;

public class TestList {

    public static void main(String[] args) {

        ArrayList<Personne> personnes = new ArrayList<>();

        personnes.add(new Personne("Aymane", 30));
        personnes.add(new Personne("Sara", 23));
        personnes.add(new Personne("Ali", 27));
        personnes.add(new Personne("Zineb", 35));
        personnes.add(new Personne("Yassine", 25));

        System.out.println("Liste non triée :");
        for (Personne p : personnes) {
            System.out.println(p);
        }

        Collections.sort(personnes);

        System.out.println("\nListe triée par âge :");
        for (Personne p : personnes) {
            System.out.println(p);
        }

        Personne recherche = new Personne("Sara", 23);

        if (personnes.contains(recherche)) {
            System.out.println("\nSara existe dans la liste.");
        } else {
            System.out.println("\nSara n'existe pas dans la liste.");
        }

        personnes.remove(recherche);

        System.out.println("\nListe après suppression :");
        for (Personne p : personnes) {
            System.out.println(p);
        }
    }
}

