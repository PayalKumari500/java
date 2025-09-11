//print the given pattern //star traingle horizontal flip
// * * * *
// * * *
// * * 
// *
import java.util.Scanner;
public class reversestartraingle{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a n:");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=n;j>=i;j--){ //coulmn // for(int j=1;j<=n+1-i;j++){
                System.out.print ("* ");
            }
            System.out.println();
        }
    }
}