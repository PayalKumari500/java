//print the given pattern
// A
// A B
// A B D
// A B C D
import java.util.Scanner;
public class alphabettriangle{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a n:");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){ //rows
            for(int j=1;j<=i;j++){  //columns
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
}
