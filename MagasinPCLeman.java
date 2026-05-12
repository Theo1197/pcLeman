//création de la classe MagasinPCLeman

package ch.schulz.pcleman;

import java.util.ArrayList;

public class MagasinPCLeman {
	public static void main(String[] args) {
  ArrayList<Produit> stock =  new ArrayList <>();
  
  stock.add(new Produit("PC-001", "Dell XPS 13",           1299.00,  5));
  stock.add(new Produit("PC-002", "MacBook Air M2",        1499.00,  3));
  stock.add(new Produit("PE-010", "Souris Logitech MX",      89.50, 12));
  stock.add(new Produit("PE-011", "Clavier Keychron",        145.00,  8));
  stock.add(new Produit("AC-100", "Sac à dos Targus",         49.90, 20));

  //affichage des produits 
  
  System.out.println("Catalogue PC Léman");
  
  afficherTousLesProduits(stock);
  
  //recherche de produit 
  
  System.out.println("recherche de produit");
  
  String referenceRecherchee = "PE-010";
  int indexTrouve = rechercherProduit(stock, referenceRecherchee);

  if (indexTrouve != -1) {
      Produit produitTrouve = stock.get(indexTrouve);
      System.out.println("  Produit trouvé à l'index [" + indexTrouve + "] :");
      System.out.printf("    %-10s | %-25s | %8.2f CHF | Quantité : %d%n",
              produitTrouve.getReference(),
              produitTrouve.getNom(),
              produitTrouve.getPrix(),
              produitTrouve.getQuantiteStock());
  } else {
      System.out.println("   Produit \"" + referenceRecherchee + "\" introuvable dans le stock.");
  }

 //
  
  double valeurTotale = calculerValeurTotale(stock);
  System.out.printf("  Valeur totale du stock : %,.2f CHF%n", valeurTotale);
 
  
		
	}
	
	//affichage de tous les produits
	
    public static void afficherTousLesProduits(ArrayList<Produit> stock) {
    	 
        
        System.out.println();
        System.out.printf("  %-10s | %-25s | %12s | %s%n",
                "Référence", "Nom du produit", "Prix (CHF)", "Quantité");
        
 
        
        for (Produit p : stock) {
            System.out.printf("  %-10s | %-25s | %10.2f   | %d%n",
                    p.getReference(),
                    p.getNom(),
                    p.getPrix(),
                    p.getQuantiteStock());
        }
        System.out.println();
    }
    
    //Rechercher produit 

    public static int rechercherProduit(ArrayList<Produit> stock, String reference) {
    	 
    
        for (int i = 0; i < stock.size(); i++) {
            if (stock.get(i).getReference().equals(reference)) {
                return i;   
        }
                 
        }
        return -1;
    }
    
    
    //calcul de la valeur totale du stock 
    
    public static double calculerValeurTotale(ArrayList<Produit> stock) {
    	 
        double total = 0.0;
 
        for (Produit p : stock) {
            total += p.getPrix() * p.getQuantiteStock();
        }
 
        return total;
    }
}
