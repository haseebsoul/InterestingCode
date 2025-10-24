package MultipleConditions.java;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
public class IntegerTwoDigitNum {
    public static void main(String[] args ) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int num=sc.nextInt();
        if(num>0)
        {
            if(num>9  && num<100){
                System.out.println("The number you enter is a two number integer :");
            }
        } else if(num<0){
            num=num*-1;
            if(num>9 && num<100){
                System.out.println("The number you enter is a two number integer :");
            }
        } else if (num==0) {
            System.out.println("Your number is zero :"+num );
            TimeUnit.SECONDS.sleep(3);
            System.out.println("Enter something that you want to add or subtract or multiplied :");
            int num1=sc.nextInt();

            num=num+num1;
            System.out.println(""+num1+" Given number"+"The result after adition"+" "+num);
            num=num*num;
            System.out.println("Your number after add and multiplication by itself is :" );
            TimeUnit.SECONDS.sleep(3);
            System.out.println(num);
            if(num>9 && num<100){
                System.out.println("now it become two digit ohho :");
            } else {
                System.out.println("Not two digit number");
            }

        }
    }
}
