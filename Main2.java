import java.util.Scanner;
public class Main2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        System.out.print("Enter the digit to check: ");
        int digit=sc.nextInt();
         num=Math.abs(num);  
        boolean found = false;
        while (num >0){
            if (num % 10==digit) {
                found=true;
                break;
            }
            num=num/10;
        }
        if (found)
            System.out.println("Digit is present in the number");
        else
            System.out.println("Digit is not present in the number");
    }
}
