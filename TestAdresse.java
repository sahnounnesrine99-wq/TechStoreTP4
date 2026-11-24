package techstore;

public class TestAdresse {
    public static void main(String[] args) {
        // Constructeur + toString
        Adresse a1 = new Adresse("Monastir", 5000);
        System.out.println("a1 : " + a1);

        // Getters
        System.out.println("Gouvernorat : " + a1.getGouvernorat());
        System.out.println("Code postal : " + a1.getCodePostal());

        // Setters
        a1.setGouvernorat("Ben Arous");
        a1.setCodePostal(1133);
        System.out.println("Après modification : " + a1);

        // Plusieurs objets indépendants
        Adresse a2 = new Adresse("Jendouba", 8160);
        System.out.println("a2 : " + a2);
        System.out.println("a1 (inchangée) : " + a1);
    }
}