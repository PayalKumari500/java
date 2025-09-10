//print the given patterns
//****
//****
//****
//****
// import java.util.Scanner;
// public class starrec{
//     public static void main(String[]argss){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a rows :");
//         int m = sc.nextInt();
//         System.out.println("enter a columns :");
//         int n = sc.nextInt();
//         for(int i=1;i<=m;i++){
//             for(int j=1;j<=n;j++){
//                  System.out.print("* ");

//             }
//             System.out.println(); //enter means next line
            
//         }

//     }
// }
//same question diff method :

import java.util.Scanner;
public class starrec{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a rows nd columns :");
        int m = sc.nextInt();
        int n = sc.nextInt();
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                 System.out.print("* ");
            }
            System.out.println();
        }
    }
}

