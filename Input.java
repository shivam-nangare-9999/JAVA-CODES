import java.math.BigInteger;
import java.util.Scanner;

public class Input {
   public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);
       System.out.println("Enter 1st Number: ");
       int num1 = sc.nextInt();

       System.out.println("Enter 2nd Number: ");
       int num2 = sc.nextInt();

       int sum = num1 + num2;
       System.out.println("The Addition is: " + sum);

       BigInteger bg = sc.nextBigInteger();
       System.out.println("Big integer is: "+ bg);

       Boolean flag = sc.nextBoolean();
       System.out.println("Flag is: "+ flag);

       float floatvalue = sc.nextFloat();
       System.out.println("Float Value is: "+floatvalue);


    }
}
