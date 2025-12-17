import java.util.Scanner;
public class Main8{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        num = Math.abs(num);  
        int maxDigit=0;
        while (num>0){
            int digit=num%10;
            if (digit>maxDigit) {
                maxDigit=digit;
            }
            num = num / 10;
        }
        System.out.println("Largest digit is: "+maxDigit);
    }
}
