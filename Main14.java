import java.util.Scanner;
public class Main14{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number: ");
        long num = sc.nextLong();
        if (num==0) {
            System.out.println("Zero");
            return;
        }
         num=Math.abs(num);
         String[] words = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };
         long rev=0;
        while(num>0){
            rev=rev*10+num%10;
            num=num/10;
        }

        while (rev>0){
            int digit=(int)(rev%10);
            System.out.print(words[digit]+" ");
            rev=rev/10;
        }
    }
}
