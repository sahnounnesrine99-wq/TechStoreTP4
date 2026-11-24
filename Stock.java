package techstore;

import java.util.ArrayList;

public class Stock {
    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<>();
    }

    public Stock(ArrayList<Element> articleList) {
        this.articleList = (articleList != null) ? articleList : new ArrayList<>();
    }

    public Stock(ArrayList<String> noms, ArrayList<Double> prix, ArrayList<Long> quantites) {
        this();
        int n = Math.min(noms.size(), Math.min(prix.size(), quantites.size()));
        for (int i = 0; i < n; i++) {
            ajouterArticle(noms.get(i), prix.get(i), quantites.get(i));
        }
    }

    public ArrayList<Element> getArticleList() { return articleList; }
    public int getArticleNb() { return articleList.size(); }

    public void setArticleList(ArrayList<Element> articleList) {
        this.articleList = (articleList != null) ? articleList : new ArrayList<>();
    }

    public void ajouterArticle(Article article, long quantite) {
        if (article == null || quantite < 0) return;
        articleList.add(new Element(article, quantite));
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        ajouterArticle(new Article(nom, prix), quantite);
    }

    public Element trouverArticle(String reference) {
        for (Element e : articleList) {
            if (e.getArticle().getReference().equals(reference)) return e;
        }
        return null;
    }

    public boolean modifierArticle(String reference, String nom, double prix, long quantite) {
        Element e = trouverArticle(reference);
        if (e == null || quantite < 0) return false;
        e.getArticle().modifier(nom, prix);
        e.setQuantite(quantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        return articleList.removeIf(e -> e.getArticle().getReference().equals(reference));
    }

    public boolean incrementerQuantiteArticle(String reference, long q) {
        Element e = trouverArticle(reference);
        return e != null && e.incrementerQuantite(q);
    }

    public boolean decrementerQuantiteArticle(String reference, long q) {
        Element e = trouverArticle(reference);
        return e != null && e.decrementerQuantite(q);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
        for (Element e : articleList) {
            sb.append(e).append("\n");
        }
        return sb.toString();
    }
}