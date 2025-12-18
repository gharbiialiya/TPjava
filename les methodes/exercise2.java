import java.util.Scanner;

public class exercise2 {
    public static int lectureN(int n){
        Scanner sc=new Scanner(System.in);
        System.out.println("donner un nombre");
        n=sc.nextInt();
        while (n<0) {
             System.out.println("donner un nombre");
             n=sc.nextInt();
            }
        return n;
    }
public static boolean estpair(int n) {
        
       
                return (n%2==0);
}
public static void main(String[] args) {
     for(int i=1;i<10;i++){
         i=lectureN(i);
        if(estpair(i)==true){
    System.out.println(i);    

}}
}
}


