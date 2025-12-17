import java.util.Scanner;
public class Main11{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.print("Enter a number: ");
        int num=sc.nextInt();
        num=Math.abs(num);  
        int evenSum=0,oddSum=0;
         while (num>0){
            int digit=num % 10;
            if (digit%2==0)
                evenSum+=digit;
            else
                oddSum+=digit;
             num=num/10;
        }
        int difference=evenSum-oddSum;
        System.out.println("Difference (Even Sum-Odd Sum) = "+difference);
    }
}
