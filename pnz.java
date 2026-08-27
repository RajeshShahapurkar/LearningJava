import java.util.Scanner;

public class pnz{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        if(n>=1){
            System.out.println("positive");
        }
        else if(n==0){
            System.out.println("zero");
        }
        else{
            System.out.println("Negative");
        }
    }
}