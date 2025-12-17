import java.util.Scanner;
public class Main6{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        num=Math.abs(num);   
        int lastDigit=num%10;
        int firstDigit=num;
         int digits=0;
        int temp=num;
         while (temp>0){
            digits++;
            temp=temp/10;
        }
        while (firstDigit>=10){
            firstDigit=firstDigit/10;
        }
        int power=(int)Math.pow(10,digits-1);
        int middle=num%power;
        middle=middle/10;
        int swapped =lastDigit*power+middle*10+firstDigit;

        System.out.println("Number after swapping: " + swapped);
    }
}
