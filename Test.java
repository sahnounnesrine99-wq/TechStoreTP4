package techstore;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        // 1. Listes de départ : noms, prix, quantités (même position = même article)
        ArrayList<String> noms = new ArrayList<>();
        ArrayList<Double> prix = new ArrayList<>();
        ArrayList<Long> quantites = new ArrayList<>();

        noms.add("Micro Casque 588 Filaire");  prix.add(89.0);   quantites.add(10L);
        noms.add("Clavier Logitech K380");     prix.add(120.0);  quantites.add(15L);
        noms.add("Souris Gaming RGB");         prix.add(65.0);   quantites.add(20L);

        // 2. Création du stock à partir des trois listes
        Stock stock = new Stock(noms, prix, quantites);

        Scanner sc = new Scanner(System.in);
        int choix;

        // 3. Menu du gérant : se répète jusqu'à ce que le choix soit 5
        do {
            System.out.println("========== GESTION DU STOCK TECHSTORE ==========");
            System.out.println("0 - Ajouter un article");
            System.out.println("1 - Augmenter la quantité d’un article");
            System.out.println("2 - Modifier un article");
            System.out.println("3 - Supprimer un article");
            System.out.println("4 - Consulter le stock");
            System.out.println("5 - Quitter");
            System.out.print("Votre choix : ");
            choix = lireEntier(sc);

            switch (choix) {

                case 0: { // Ajouter un article
                    System.out.print("Nom : ");
                    String nom = sc.nextLine().trim();
                    System.out.print("Prix (TND) : ");
                    double p = lireDouble(sc);
                    System.out.print("Quantité : ");
                    long q = lireEntier(sc);
                    if (nom.isEmpty() || p < 0 || q < 0) {
                        System.out.println("Données invalides : article non ajouté.");
                    } else {
                        stock.ajouterArticle(nom, p, q);
                        System.out.println("Article ajouté avec succès.");
                    }
                    break;
                }

                case 1: { // Augmenter la quantité
                    System.out.print("Référence de l'article : ");
                    String ref = sc.nextLine().trim();
                    System.out.print("Quantité à ajouter : ");
                    long q = lireEntier(sc);
                    if (stock.trouverArticle(ref) == null)
                        System.out.println("Article introuvable.");
                    else if (stock.incrementerQuantiteArticle(ref, q))
                        System.out.println("Quantité augmentée.");
                    else
                        System.out.println("Quantité invalide (doit être > 0).");
                    break;
                }

                case 2: { // Modifier un article
                    System.out.print("Référence de l'article : ");
                    String ref = sc.nextLine().trim();
                    if (stock.trouverArticle(ref) == null) {
                        System.out.println("Article introuvable.");
                        break;
                    }
                    System.out.print("Nouveau nom : ");
                    String nom = sc.nextLine().trim();
                    System.out.print("Nouveau prix : ");
                    double p = lireDouble(sc);
                    System.out.print("Nouvelle quantité : ");
                    long q = lireEntier(sc);
                    if (nom.isEmpty() || p < 0 || q < 0)
                        System.out.println("Données invalides : modification annulée.");
                    else if (stock.modifierArticle(ref, nom, p, q))
                        System.out.println("Article modifié (la référence a pu changer, consultez le stock).");
                    break;
                }

                case 3: { // Supprimer un article
                    System.out.print("Référence de l'article : ");
                    String ref = sc.nextLine().trim();
                    if (stock.supprimerArticle(ref))
                        System.out.println("Article supprimé.");
                    else
                        System.out.println("Article introuvable.");
                    break;
                }

                case 4: // Consulter le stock
                    if (stock.getArticleNb() == 0)
                        System.out.println("Le stock est vide.");
                    else
                        System.out.print(stock);   // appelle Stock.toString()
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 5);

        sc.close();
    }

    // Lit un entier ; retourne -1 si la saisie n'est pas un nombre
    private static int lireEntier(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Lit un décimal (accepte la virgule) ; retourne -1 si la saisie est invalide
    private static double lireDouble(Scanner sc) {
        try {
            return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}