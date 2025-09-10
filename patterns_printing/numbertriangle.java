//print the given pattern
// 1
// 1 2
// 1 2 3 
// 1 2 3 4
import java.util.Scanner;
public class numbertriangle{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a n:");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print (j+" ");
            }
            System.out.println();
        }
    }
}
