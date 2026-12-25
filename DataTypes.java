public class DataTypes {
   public static void main() {


       //Number Data types- short , byte ,int , long
       byte num1 = 127;
       long newnum = num1; //implicit conversion
       System.out.println(num1);

       //Explicit Conversion
       long value1 = 123456789;
       int value2 = (int)value1;
       System.out.println(value2);

       short num2 = 500;
       System.out.println(num2);

       long num3 = 1000;
       System.out.println(num3);

       //Float
       float num4 = 10.1f;
       System.out.println(num4);

       double num5 = 20.983632; //Here is no need to add f like this 10.7235f
       System.out.println(num5);

       int num6 = 920232;
       System.out.println(num6);

       boolean isJavaEasy = true;
       System.out.println(isJavaEasy);

       char firstcharacter = 'a'; //Every time for single character use
                                 // single quote' ' to print single character
       System.out.println("My First Character Is: "+ (char) (firstcharacter+2));


    }
}
