package EX1;

public class Personne implements Comparable<Personne> {

    private String nom;
    private int age;

    
    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

  
    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Personne)) return false;

        Personne p = (Personne) obj;
        return this.age == p.age && this.nom.equals(p.nom);
    }

   
    @Override
    public int hashCode() {
        return nom.hashCode() + age;
    }

    
    @Override
    public int compareTo(Personne p) {
        return Integer.compare(this.age, p.age);
    }

  
    @Override
    public String toString() {
        return "Nom: " + nom + ", Age: " + age;
    }
}


