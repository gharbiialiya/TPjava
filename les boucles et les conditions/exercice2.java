import java.util.Scanner;
public class exercice2 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x;
        System.out.println("Donner le numero de mois");
        x=sc.nextInt();
        switch (x) {
            case 12,1,2:
            System.out.println("hiver");
            break;
            case 3,4,5:
            System.out.println("printemps");
            break;
            case 6,7,8:
            System.out.println("été");
            break;
            case 9,10,11:
            System.out.println("automne");
            break;
            
            default:
            System.out.println("saisie invalide");

        }
}}
