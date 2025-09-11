//print the given pattern //star traingle horizontal flip
// 1 2 3 4
// 1 2 3
// 1 2 
// 1
import java.util.Scanner;
public class reversenumtriangle{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a n:");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n+1-i;j++){ //coulmn // for(int j=1;j<=n+1-i;j++){
             
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
}