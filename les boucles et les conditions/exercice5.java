
import java.util.Scanner;

public class exercice5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("donner un mois entre 1 et 12");
        int mois=sc.nextInt();
        while(mois<1||mois>12){
            System.out.print("donner un mois entre 1 et 12");
            mois=sc.nextInt();
            }
        System.out.println("enrtrez une année");
        int annee=sc.nextInt();
        int jours=0;
        switch (mois) {
            case 1: case 3: case 5 : case 8 : case 12 : case 7: case 10:
            jours=31;
            break;
            case 4,6,9,11:
            jours=30;
            break;
            case 2:
            if((annee % 4==0 )&&(annee%100!=0)||(annee % 400==0)){
                jours=29;
            }
            else{
                jours=28;
            }
            break;


        }
        System.out.println("En   "+annee+"   le mois numero "+mois+" a "+jours+"  jours");


    
    
}}