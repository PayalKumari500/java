//print the given pattern
// A B C D
// A B C
// A B 
// A 
import java.util.Scanner;
public class alphareversetriangle{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a n:");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){ //rows
            for(int j=1;j<=n+1-i;j++){  //columns
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
}
