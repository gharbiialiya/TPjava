public class operationlogique {
    public static void main(String[] args) {
        int a=6, b=21;
        Boolean Res;
        Res=a>b;
        System.out.println("(a>b)?"+Res);
        Res=!(a>b);
        System.out.println("a<b?"+Res);
        Res=a<b;
        System.out.println("a<b?"+Res);
        Res=a==b;
        System.out.println("a==b?"+Res);
        Res=a!=b;
        System.out.println("a!=b?"+Res);
        Res=(a<b)&(a==b);
        System.out.println("(a<b)&(a==b)?"+Res);
        Res=(a<b)|(a==b);
        System.out.println("(a<b)|(a==b)?"+Res);
        Res=(a<b)^(a==b);
        System.out.println("(a<b)&(a==b)?"+Res);
        Res=a<b?true:false;
        System.out.println("a<b?true:false "+Res);




    }
}