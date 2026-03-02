import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.USD to INR\n2.INR to USD");
        int ch=sc.nextInt();

        switch(ch){
            case 1:
                System.out.print("Enter USD:");
                float usd=sc.nextFloat();
                System.out.println("INR="+(usd*83.0));
                break;
            case 2:
                System.out.print("Enter INR:");
                Float inr=sc.nextFloat();
                System.out.println("USD="+(inr/83.0));
                break;
            default:
                System.out.println("Invalid");


        }
    }
}


//import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.USD to INR\n2.INR to USD");
        int ch=sc.nextInt();

        switch(ch){
            case 1:
                System.out.print("Enter USD:");
                float usd=sc.nextFloat();
                System.out.println("INR="+(usd*83.0));
                break;
            case 2:
                System.out.print("Enter INR:");
                Float inr=sc.nextFloat();
                System.out.println("USD="+(inr/83.0));
                break;
            default:
                System.out.println("Invalid");
        }
    }
}


//import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.USD to INR\n2.INR to USD");
        int ch=sc.nextInt();

        switch(ch){
            case 1:
                System.out.print("Enter USD:");
                float usd=sc.nextFloat();
                System.out.println("INR="+(usd*83.0));
                break;
            case 2:
                System.out.print("Enter INR:");
                Float inr=sc.nextFloat();
                System.out.println("USD="+(inr/83.0));
                break;
            default:
                System.out.println("Invalid");
        }
    }
}
