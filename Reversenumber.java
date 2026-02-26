import java.util.Scanner;
public class Reversenumber{
    public static void main(String[] madhu){
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        while(number>0){
            int lastdigit=number%10;
            System.out.print(lastdigit);
            number/=10;
        }
        System.out.println();


    }
}