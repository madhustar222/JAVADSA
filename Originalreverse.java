import java.util.Scanner;
public class Originalreverse {
    public static void main(String[] madhu){
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        int rev=0;
        while(number>0){
              int lastdigit=number%10;
              rev=rev*10+lastdigit;
              number/=10;
        }
        System.out.println(rev);

    }
}
