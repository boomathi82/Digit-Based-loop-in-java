import java.util.Scanner;
public class Main4{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        num=Math.abs(num);   
        int prev=10;        
        boolean ascending=true;
         while (num>0){
            int digit=num%10;

            if (digit>prev) {
                ascending = false;
                break;
            }
            prev=digit;
            num=num/10;
        }

        if (ascending)
            System.out.println("Digits are in ascending order");
        else
            System.out.println("Digits are not in ascending order");
    }
}
