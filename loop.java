import java.util.Scanner;
public class loop {
    public static void main(String[] args){
        int i = 5;
        while(i != 0){
            System.out.println("Hello" + i);
            i--;
        }
        i = 5;
        do{
            System.out.println("hi" + i);
            i++;
        }while( i <= 10);
        for(int j = 0; j < 5;j++){
            System.out.println("Hehe"+ (j+1));
        }
        Scanner scn = new Scanner(System.in);
        String str = scn.next();
        for(int j =  0; j < 5;j++){
            System.out.println("str" + j);
        }
    }
}
