import java.util.Scanner;

public class exercice6 {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x,j,i;
        do{
            System.out.println("enter the number of lines:");
            x=sc.nextInt();

        }
        while(x<=0);
        System.err.println("enter the number of lines:"+x);
        for(i=1;i<=x;j++){
            for(j=1;j<=i;j++){
                System.out.println("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
