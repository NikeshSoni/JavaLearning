// Topic we cover in this file --  Area of circal 

import java.util.Scanner;

public class input {

    public static void main(String arhs[]) {
        Scanner sc = new Scanner(System.in);
        // String input = sc.next();
        // System.out.println(input);
        // if i pass only Nikesh then its print (Nikesh)
        // but if i do Nikesh Soni then prient - Nikesh 

        // i want to print to full name then 
        // String name = sc.nextLine();
        // System.err.println(name); // Working 
        // int num = sc.nextInt();
        // System.out.print(num); // Working 
        // float desimalNum = sc.nextFloat();
        // System.out.println(desimalNum);
        // nextByte 
        // nextFloat
        // nextDouble 
        // nextBoolean
        // nextShort
        // nextLong 
        // boolean boo = sc.nextBoolean();
        // System.out.println(boo);
        // =========================
        // int sum1 = sc.nextInt();
        // int sum2 = sc.nextInt();
        // // int sum3 = sum1 + sum2;
        // int sum3 = sum1 * sum2;
        // System.out.println(sum3);
        //   Area of circal 
        float red = sc.nextFloat();

        float area = 3.14f * red * red;

        System.out.println(area);

        // System.out.println(sum2);
    }

}
