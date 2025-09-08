public class numberssqaure{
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

