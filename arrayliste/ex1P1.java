import java.util.*;

public class ex1P1 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
          ArrayList<Integer> notes = new ArrayList<>();
          System.out.print("combien de notes voulez vous saisir :");
        int n = sc.nextInt();
          for (int i = 0; i < n; i++) {
            int note;
            do {
                System.out.print("Donner la note " + (i + 1) + " (0..20) : ");
                note = sc.nextInt();
            } while (note < 0 || note > 20);
             notes.add(note);
        }
        Iterator<Integer> it = notes.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
        System.out.println(" Note maximale : " + Collections.max(notes));
        double somme = 0;
        for (int x : notes) somme += x;
        double moyenne = somme / notes.size();
        System.out.println(" Moyenne : " + moyenne);
        System.out.print("Donner une note à supprimer : ");
        int ab = sc.nextInt();
         if (notes.contains(ab)) {
            notes.remove(Integer.valueOf(ab));
            System.out.println(" Note supprimée !");
        } else {
            System.out.println(" Note non trouvée !");
        }
        System.out.println("Liste après suppression : " + notes);
        Collections.sort(notes);
        System.out.println("Liste triée : " + notes);
    

        while (it.hasNext()) {
            if (it.next() > 18) {
                it.remove();}
             }
}}
