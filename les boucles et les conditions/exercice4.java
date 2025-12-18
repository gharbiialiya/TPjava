import java.util.Scanner;
public class exercice4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int i ; int x; int f;
        System.out.println("donner un entier");
        x=sc.nextInt();
        while(x<0){
            System.out.println("donner un entier");
            x=sc.nextInt();
    }
    if(x==0){
        System.out.println("le factoriel de 0 est 1");

    }
    else{
        f=1;
        for (i=1 ; i<=i ; i++){
            f=f*i;
        }
        System.out.println(x+"!="+f);

    }

}}