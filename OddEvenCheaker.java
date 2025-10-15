import java.util.Scanner;
public class OddEvenCheaker {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a integer of your choice\t");
        int number = input.nextInt();
        if(number%2 == 0){
            System.out.print("The integer is a even number \n");
        } else {
            System.out.print("The integer is a odd number\n");
        }
        input.close();
    }
}