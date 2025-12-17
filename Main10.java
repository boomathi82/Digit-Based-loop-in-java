import java.util.Scanner;
public class Main10{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        num=Math.abs(num);   
        boolean hasEven=false;
        boolean hasOdd=false;
        while (num>0){
            int digit=num%10;
            if (digit%2==0)
                hasEven=true;
            else
                hasOdd=true;
            num=num/10;
        }
         if (hasEven && hasOdd)
            System.out.println("Digits are Mixed (Even and Odd)");
        else if (hasEven)
            System.out.println("All digits are Even");
        else
            System.out.println("All digits are Odd");
    }
}
