import java.util.Scanner;
public class twodigit{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int n;
        n = sc.nextInt();
        if(n>9 && n<100){
            System.out.println("this is two digit number :");
        }
        else{
            System.out.println("this is not a two digit number :");
        }


    }
}