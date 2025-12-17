import java.util.Scanner;
public class Main7{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        long num=sc.nextLong();
        num=Math.abs(num); 
        int[] freq=new int[10];
        while (num>0){
            int digit=(int)(num % 10);
            freq[digit]++;
            num=num/10;
        }
        System.out.println("Digit Frequency:");
        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                System.out.println(i + " : " +freq[i]);
            }
        }
    }
}
