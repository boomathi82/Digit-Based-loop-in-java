import java.util.Scanner;
public class Main12{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        long num=sc.nextLong();
        num=Math.abs(num);   
         long result=0;
        long place=1;
        while (num>0) {
            int digit=(int)(num % 10);

            if (digit!=0) {
                result=result+digit*place;
                place=place*10;
            }

            num=num/10;
        }

        System.out.println("Number after removing zeroes: " + result);
    }
}
