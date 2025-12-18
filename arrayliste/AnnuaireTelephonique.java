import java.util.*;
public class AnnuaireTelephonique {
    private static HashMap<String, String> annuaire = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        afficherMenu();
    }

    public static void afficherMenu() {
        int choix;
        
        do {
            System.out.println("\n=== ANNuaire Téléphonique ===");
            System.out.println("1. Ajouter un contact");
            System.out.println("2. Rechercher un contact");
            System.out.println("3. Modifier un numéro");
            System.out.println("4. Supprimer un contact");
            System.out.println("5. Afficher tous les contacts");
            System.out.println("6. Quitter ");
            System.out.print("Votre choix : ");
            
            choix = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (choix) {
                case 1:
                    ajouterContact();
                    break;
                case 2:
                    rechercherContact();
                    break;
                case 3:
                    modifierNumero();
                    break;
                case 4:
                    supprimerContact();
                    break;
                case 5:
                    afficherTousContacts();
                    break;
                case 6:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 6);
    }

    public static void ajouterContact() {
        System.out.print("Entrez le nom du contact : ");
        String nom = scanner.nextLine();
        
        System.out.print("Entrez le numéro de téléphone : ");
        String numero = scanner.nextLine();
        
        if (annuaire.containsKey(nom)) {
            System.out.println("Ce contact existe déjà !");
        } else {
            annuaire.put(nom, numero);
            System.out.println("Contact ajouté avec succès !");
        }
    }

    public static void rechercherContact() {
        System.out.print("Entrez le nom du contact à rechercher : ");
        String nom = scanner.nextLine();
        
        if (annuaire.containsKey(nom)) {
            String numero = annuaire.get(nom);
            System.out.println("Nom : " + nom + " Numéro : " + numero);
        } else {
            System.out.println("Contact introuvable !");
        }
    }

    public static void modifierNumero() {
        System.out.print("Entrez le nom du contact à modifier : ");
        String nom = scanner.nextLine();
        
        if (annuaire.containsKey(nom)) {
            System.out.print("Entrez le nouveau numéro : ");
            String nouveauNumero = scanner.nextLine();
            
            annuaire.replace(nom, nouveauNumero);
            System.out.println("Numéro modifié avec succès !");
        } else {
            System.out.println("Contact introuvable !");
        }
    }

    public static void supprimerContact() {
        System.out.print("Entrez le nom du contact à supprimer : ");
        String nom = scanner.nextLine();
        
        if (annuaire.containsKey(nom)) {
            annuaire.remove(nom);
            System.out.println("Contact supprimé avec succès !");
        } else {
            System.out.println("Contact introuvable !");
        }
    }

    public static void afficherTousContacts() {
        if (annuaire.isEmpty()) {
            System.out.println("L'annuaire est vide !");
        } else {
            System.out.println("\n=== LISTE DES CONTACTS ===");
            for (Map.Entry<String, String> entry : annuaire.entrySet()) {
                System.out.println("Nom : " + entry.getKey() + " Numéro : " + entry.getValue());
            }
        }
    }
}
