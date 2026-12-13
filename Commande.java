public class Commande {

    private int id;
    private String produit;
    private double prix;
    private int quantite;

    public Commande(int id, String produit, double prix, int quantite) {
        this.id = id;
        this.produit = produit;
        this.prix = prix;
        this.quantite = quantite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProduit() {
        return produit;
    }

    public void setProduit(String produit) {
        this.produit = produit;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double calculerTotal() {
        return prix * quantite;
    }

    public void afficherCommande() {
        System.out.println("ID : " + id);
        System.out.println("Produit : " + produit);
        System.out.println("Prix : " + prix + " DH");
        System.out.println("Quantite : " + quantite);
        System.out.println("Total : " + calculerTotal() + " DH");
    }

    public static void main(String[] args) {
        Commande commande = new Commande(1, "PC", 4500, 2);
        commande.afficherCommande();
    }
}
