//print given pattern if n is 4
// a b c d
// a b c d
// a b c d
// a b c d

//ascii value se solve 
import java.util.Scanner;
public class alphabetsquare{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a n:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){ //rows
            for(int j=1;j<=n;j++){  //columns
            System.out.print((char)(j+64)+" ");
        }
        System.out.println();
        }
    }
}


