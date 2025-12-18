import java.util.*;

public class GestionNotes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> notes = new ArrayList<>();
        System.out.print("Donner les notes (n > 0) : ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int note;
            do {
                System.out.print("Donner la note " + (i + 1) + " (0..20) : ");
                note = sc.nextInt();
            } while (note < 0 || note > 20);

            notes.add(note);
        }
        System.out.println("\nListe des notes (avec Iterator) :");
        Iterator<Integer> it = notes.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
        System.out.println("→ Note maximale : " + Collections.max(notes));
        double somme = 0;

        for (int x : notes) somme += x;
        double moyenne = somme / notes.size();
        System.out.println("→ Moyenne : " + moyenne);
        System.out.print("\nDonner une note à supprimer : ");
        int ns = sc.nextInt();

        if (notes.contains(ns)) {
            notes.remove(Integer.valueOf(ns));
            System.out.println("→ Note supprimée !");
        } else {
            System.out.println("→ Note non trouvée !");
        }
        System.out.println("Liste après suppression : " + notes);
        Collections.sort(notes);
        System.out.println("Liste triée : " + notes);
        Iterator<Integer> it2 = notes.iterator();

        while (it2.hasNext()) {
            if (it2.next() > 18) {
                it2.remove();
            }
        }
        System.out.println("Liste après suppression des notes > 18 : " + notes);
        System.out.print("\nChercher une note : ");
        int nc = sc.nextInt();

        int pos = notes.indexOf(nc);
        if (pos != -1)
            System.out.println("→ Note trouvée à la position : " + pos);
        else
            System.out.println("→ Note introuvable.");

        System.out.print("\nDonner l'ancienne note à modifier : ");
        int oldNote = sc.nextInt();

        if (notes.contains(oldNote)) {
            System.out.print("Donner la nouvelle note : ");
            int newNote = sc.nextInt();

            int index = notes.indexOf(oldNote);
            notes.set(index, newNote);

            System.out.println("→ Modification réussie !");
        } else {
            System.out.println("→ Note à modifier introuvable.");
        }

        System.out.println("\nListe finale : " + notes);
    }
}
