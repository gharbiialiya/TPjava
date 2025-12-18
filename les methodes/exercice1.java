public class exercice1 {
    public static void deux(int x) {
        x=x+1;}

    public static void un (int x) {
        x=x+1;
        deux(x);}

    public static void main(String[] args) {
        int a,b;
        a=10;
        deux(a);
        deux(a);
        un(a);
        b=3;
        un(b);
        un(b);
        deux(b);
        System.out.println(a);
        System.out.println(b);

    }
}
