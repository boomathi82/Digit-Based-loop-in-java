import java.util.Scanner;
public class Main1{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=sc.nextInt();
        n = Math.abs(n);  
         while (n>=10) {
          n=n/10;
        }
        if (n%2==0)
            System.out.println("First digit is Even");
        else
            System.out.println("First digit is Odd");
    }
}
