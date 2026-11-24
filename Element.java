package techstore;

public class Element {
    private Article article;
    private long quantite;

    public Element(Article article, long quantite) {
        this.article = article;
        this.quantite = Math.max(0, quantite);
    }

    public Element(String nom, double prix, long quantite) {
        this(new Article(nom, prix), quantite);
    }

    public Article getArticle() { return article; }
    public long getQuantite() { return quantite; }
    public String getReferenceArticle() { return article.getReference(); }
    public String getNomArticle() { return article.getNom(); }
    public double getPrixArticle() { return article.getPrix(); }

    public void setArticle(Article article) { this.article = article; }

    public void setQuantite(long quantite) {
        if (quantite >= 0) this.quantite = quantite;
    }

    public boolean incrementerQuantite(long q) {
        if (q <= 0) return false;
        quantite += q;
        return true;
    }

    public boolean decrementerQuantite(long q) {
        if (q <= 0 || q > quantite) return false;
        quantite -= q;
        return true;
    }

    public void modifier(String nom, double prix, long quantite) {
        this.article = new Article(nom, prix);
        setQuantite(quantite);
    }

    public boolean equals(String reference) {
        return article.getReference().equals(reference);
    }

    public boolean equals(Article autre) {
        return autre != null && article.getReference().equals(autre.getReference());
    }

    @Override
    public String toString() {
        return "Element [article=" + article + ", quantite=" + quantite + "]";
    }
}