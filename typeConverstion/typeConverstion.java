
import java.util.Scanner;

// Topic -
// typeConverstion
//  Type Casting - narrowing converstion 
//  IMP - Sting convert into number 
// every string have a one perticular number a = 97
public class typeConverstion {

    // typeConverstion is like kisi bhi variable ki type ko change karna 
    // byte > short > int > float > long > double //  
    // converstion 
    public static void main(String args[]) {
        // int a = 25; 
        // int b = a; 

        // System.out.println(b);
        // long type ko int main convert nhi kar sakte
        // Converaition happen when 
        // a - type complate 
        // b - destination type > source type 
        // EXP --> int - 4 Byte , long 8 Byte // then not posible to 
        // change  long -- int ko convert kar sakte h but, 
        // int -- long ko nhi 
        // -- ( Not posible ) lossi converstion 
        // long a = 25;
        // int b = a;
        // -- (  posible ) 
        int a = 25;
        long b = a;

        System.out.println(b);
        //  example best 
        Scanner sc = new Scanner(System.in);
        //  int number = sc.nextFloat(); 
        // int > float
        // its showing error

        // working 
        // float num = sc.nextInt();
        // System.out.println(num);
        // //  Type Casting  
        //  Error 
        // float casting = 25.12f;
        // int castingInt = casting; 
        float casting = 25.52f;
        int castingInt = (int) casting;

        // Desimal ke baad wali value hat jati h 
        System.err.println(castingInt);

// IMP - Sting convert into number 
        char ch = 'a';  // 97 
        // char ch = 'A';  65 
        int num = ch;

        System.out.println(num);
    }
}
