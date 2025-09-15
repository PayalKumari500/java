// import java.util.Scanner;
// public class combination{
//     public static void main(String[]argss){
//         Scanner sc = new Scanner(System.in);
//         int n;
//         n = sc.nextInt();
//         int r;
//         r = sc.nextInt();
//         int nfact = 1;
//         for(int i=1;i<=n;i++){
//             nfact *= i;

//         }
//          int rfact = 1;
//         for(int i=1;i<=r;i++){
//             rfact *= i;

//         }

//         int n_rfact = 1;
//         for(int i=1;i<=n-r;i++){
//             n_rfact *= i;

//         }
//         int ncr = nfact/(rfact*n_rfact);
//         System.out.println(ncr);
        
//     }
// }  

//use of function
import java.util.Scanner;
public class combination{
    public static int fact(int x){
        int xfact = 1;
        for(int i=1;i<=x;i++){
            xfact *= i;
        }
        return xfact;
    }
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int ncr = fact(n)/(fact(r)*fact(n-r));
        System.out.println(ncr);

    }
}
