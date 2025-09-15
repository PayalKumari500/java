import java.util.Scanner;
public class Swapnumbrs{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        int a;
        a = sc.nextInt();
        int b;
        b = sc.nextInt();
        System.out.println(a+" "+b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println(a+" "+b);

        }
}