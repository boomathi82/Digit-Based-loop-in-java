import java.util.Scanner;
public class Main9{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
         System.out.print("Enter a number: ");
        int num=sc.nextInt();
         num=Math.abs(num);
        int minDigit=9;
        while (num>0){
            int digit=num % 10;
            if (digit<minDigit) {
                minDigit=digit;
            }
            num=num/10;
        }

        System.out.println("Smallest digit is: "+minDigit);
    }
}
