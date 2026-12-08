import java.util.Scanner;
public class Calculation{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Addition "+ a + " + "+b+" = "+(a+b));
        System.out.println("Subtraction "+ a + " - "+b+" = "+(a-b));
        System.out.println("Multiplication "+ a+ " * "+b+" = "+(a*b));
        if(b==0){
            System.out.println("Division by zero is not possible");
        }else{
            System.out.println("Division " + a+"/"+b+" = "+(a/b));
        }
        System.out.println("Modulus "+a+"%"+b+" = "+(a%b));

    }}
