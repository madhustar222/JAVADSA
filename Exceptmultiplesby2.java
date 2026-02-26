import java.util.Scanner;
public class Exceptmultiplesby2 {
    public static void main(String[] madhu){
        Scanner sc=new Scanner(System.in);
        
        do { 
            System.out.print("Enter a number : ");
              int number=sc.nextInt();
            if(number%2==0){
                continue;
            }
            System.out.println(number);
            
        } while (true);

    }
}
