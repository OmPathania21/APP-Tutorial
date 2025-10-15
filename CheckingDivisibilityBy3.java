import java.util.Scanner;

public class CheckingDivisibilityBy3 {
    public static void main(String[] agrs){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any integer:\t");
        int num = input.nextInt();
        if (num%3 == 0){
        System.out.print("The integer is divisible by 3\n");
        } else{
        System.out.print("The interger is not divisible by 3\n");
    }
    input.close();
}
}