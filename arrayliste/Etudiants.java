import java.util.*;

public class Etudiants {
    static HashMap<String, ArrayList<Integer>> etudiants = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choix;
        do {
            System.out.println("\n=== Menu===");
            System.out.println("1. Ajouter un étudiant");
            System.out.println("2. Ajouter une note à un étudiant");
            System.out.println("3. Calculer la moyenne d'un étudiant");
            System.out.println("4. Trouver l'étudiant avec la meilleure moyenne");
            System.out.println("5. Afficher tous les étudiants et leurs notes");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine(); 

            switch (choix) {
                case 1: ajouterEtudiant(); break;
                case 2: ajouterNote(); break;
                case 3: calculerMoyenne(); break;
                case 4: meilleurEtudiant(); break;
                case 5: afficherEtudiants(); break;
                case 0: System.out.println("Au revoir !"); break;
                default: System.out.println("Choix invalide !");
            }
        } while (choix != 0);
    }

    
    public static void ajouterEtudiant() {
        System.out.print("Nom de l'étudiant : ");
        String nom = sc.nextLine();
        System.out.print("Nombre de notes : ");
        int nbNotes = sc.nextInt();
        ArrayList<Integer> notes = new ArrayList<>();
        for (int i = 0; i < nbNotes; i++) {
            int note;
            do {
                System.out.print("Note " + (i+1) + " (0-20) : ");
                note = sc.nextInt();
            } while (note < 0 || note > 20);
            notes.add(note);
        }
        etudiants.put(nom, notes);
        System.out.println("Étudiant ajouté avec succès !");
    }

    public static void ajouterNote() {
        System.out.print("Nom de l'étudiant : ");
        String nom = sc.nextLine();
        if (etudiants.containsKey(nom)) {
            int note;
            do {
                System.out.print("Nouvelle note (0-20) : ");
                note = sc.nextInt();
            } while (note < 0 || note > 20);
            etudiants.get(nom).add(note);
            System.out.println("Note ajoutée !");
        } else {
            System.out.println("Étudiant introuvable !");
        }
    }
    public static void calculerMoyenne() {
        System.out.print("Nom de l'étudiant : ");
        String nom = sc.nextLine();
        if (etudiants.containsKey(nom)) {
            ArrayList<Integer> notes = etudiants.get(nom);
            double somme = 0;
            for (int n : notes) somme += n;
            double moyenne = somme / notes.size();
            System.out.println("Moyenne de " + nom + " : " + moyenne);
        } else {
            System.out.println("Étudiant introuvable !");
        }
    }
    public static void meilleurEtudiant() {
        String meilleurNom = null;
        double meilleureMoyenne = -1;
        for (Map.Entry<String, ArrayList<Integer>> entry : etudiants.entrySet()) {
            double somme = 0;
            for (int n : entry.getValue()) somme += n;
            double moyenne = somme / entry.getValue().size();
            if (moyenne > meilleureMoyenne) {
                meilleureMoyenne = moyenne;
                meilleurNom = entry.getKey();
            }
        }
        if (meilleurNom != null) {
            System.out.println("Meilleur étudiant : " + meilleurNom + " avec une moyenne de " + meilleureMoyenne);
        } else {
            System.out.println("Aucun étudiant !");
        }
    }

    public static void afficherEtudiants() {
        for (Map.Entry<String, ArrayList<Integer>> entry : etudiants.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}