import java.util.Scanner;
class calculator{
    public int add(int a,  int b){
         return a + b;
    }
    public int substract(int a, int b){
        return a - b;
    }
    public int multiply(int a, int b){
        return a * b;
    }
    public int div(int a,int b){
        return a / b;
    }
}
public class class_Object {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        calculator calc = new calculator();
        int x = calc.add(num1,num2);
        System.out.println(x);
        int y = calc.substract(num1,num2);
        System.out.println(y);
        int z = calc.multiply(num1,num2);
        System.out.println(z);
        float q = calc.div(num1,num2);
        System.out.println(q);
        
    }
}
