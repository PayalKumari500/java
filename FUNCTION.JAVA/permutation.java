//use of function
import java.util.Scanner;
public class permutation{
    public static int fact(int x){
        int xfact = 1;
        for(int i=1;i<=x;i++){
            xfact *= i;
        }
        return xfact;
    }
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int npr = fact(n)/(fact(n-r));
        System.out.println(npr);

    }
}
