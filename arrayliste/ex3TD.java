import java.util.*;

public class ex3TD{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donnez une phrase : ");
        String ph = sc.nextLine();
        String[] mots = ph.trim().split("\\s+");

        HashMap<String, Integer> HashMap= new HashMap<>();

        for (String mot : mots) {
            
            if (HashMap.containsKey(mot)) {
                HashMap.put(mot, HashMap.get(mot) + 1);
            } else {
        
                HashMap.put(mot, 1);
            }}
        System.out.println("\nOccurrences des mots : ");
        for (Map.Entry<String, Integer> entry : HashMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        sc.close();
    }
}

