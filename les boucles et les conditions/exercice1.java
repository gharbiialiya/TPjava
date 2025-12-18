import java.util.Scanner;

public class exercice1 {
    public static void main(String[] args) {
        float t ;
        System.out.println("donner la temperature de l'eau");
        Scanner sc=new Scanner(System.in);
        t=sc.nextFloat();
        if (t<0) {System.out.println("Glace");}
        else if (t<=100){
            System.out.println("Liquide");}
        else{
            System.out.println("Vappeur");}
sc.close();
    }}