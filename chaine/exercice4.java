import java.util.Scanner;
public class exercice4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String x;
        System.out.println("donner une chaine ");
        x=sc.nextLine();
        while (x.length()<30) {
             System.out.println("donner une chaine ");
            x=sc.nextLine();
               
        }
    }
}

