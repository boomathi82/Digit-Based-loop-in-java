import java.util.Scanner;
public class Main5{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
         System.out.print("Enter a number: ");
        int num=sc.nextInt();
        num=Math.abs(num);   
        int prev=-1;         
        boolean descending=true;
        while (num>0){
            int digit=num%10;
            if (digit<prev) {
                descending=false;
                break;
            }
            prev=digit;
            num=num/10;
        }

        if (descending)
            System.out.println("Digits are in descending order");
        else
            System.out.println("Digits are not in descending order");
    }
}
