import java.util.Scanner;

public class ArithmeticDouble {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter expression(a+b):");
        double a=sc.nextDouble();
        char op=sc.next().charAt(0);
        double b=sc.nextDouble();

        switch(op){
            case'+':System.out.println("Sum="+(a+b));break;
            case'-':System.out.println("Sum="+(a-b));break;
            case'*':System.out.println("Sum="+(a*b));break;
            case'/':
            if(b!=0)
                System.out.println("Div="+(a/b));
            else
                System.out.println("Error");
            break;
            default:System.out.println("Unknown operator");

        }
    }
}

//import java.util.Scanner;

public class ArithmeticDouble {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter expression(a+b):");
        double a=sc.nextDouble();
        char op=sc.next().charAt(0);
        double b=sc.nextDouble();

        switch(op){
            case'+':System.out.println("Sum="+(a+b));break;
            case'-':System.out.println("Sum="+(a-b));break;
            case'*':System.out.println("Sum="+(a*b));break;
            case'/':
            if(b!=0)
                System.out.println("Div="+(a/b));
            else
                System.out.println("Error");
            break;
            default:System.out.println("Unknown operator");

        }
    }
}



//import java.util.Scanner;

public class ArithmeticDouble {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter expression(a+b):");
        double a=sc.nextDouble();
        char op=sc.next().charAt(0);
        double b=sc.nextDouble();

        switch(op){
            case'+':System.out.println("Sum="+(a+b));break;
            case'-':System.out.println("Sum="+(a-b));break;
            case'*':System.out.println("Sum="+(a*b));break;
            case'/':
            if(b!=0)
                System.out.println("Div="+(a/b));
            else
                System.out.println("Error");
            break;
            default:System.out.println("Unknown operator");

        }
    }
}
