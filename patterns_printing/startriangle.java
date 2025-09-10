//print the given pattern
// *
// * *
// * * * 
// * * * *
import java.util.Scanner;
public class startriangle{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a n:");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print ("* ");
            }
            System.out.println();
        }
    }
}
