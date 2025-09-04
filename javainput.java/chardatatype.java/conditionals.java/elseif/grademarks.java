/*take input percentage of a student and print the grade according
to marks*/

import java.util.Scanner;
public class grademarks{
    public static void main(String[]argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a percentage :");
        int n = sc.nextInt(); // n is percentage
        if(n>91){
            System.out.println("excellent :");
        }
        else if(n>80){
            System.out.println("very good :");
        }
        //supose 67 hai wo to 70,60,50,40 se bhi bada haito good 
        //ke saath wo bi print hona chiye ? but nahi agr jo condition sabse 
        //coreect ho gyi uske baad koi code nhi chalegaa wahi tk ruk jayegaa
        else if(n>70){
            System.out.println(" good :");
        }
        else if(n>60){
            System.out.println("can do better :");
        }
        else if(n>50){
            System.out.println("Average marks :");
        }
        else if(n>40){
            System.out.println("below avrage :");
        }
        else{
            System.out.print("fail :");
        }

    }
}