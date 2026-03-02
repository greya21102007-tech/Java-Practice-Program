import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.C to F\n2.F to C");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter Celsius: ");
                float c = sc.nextFloat();
                System.out.println("Fahrenheit = " + ((c * 9 / 5) + 32));
                break;
            case 2:
                System.out.print("Enter Fahrenheit: ");
                float f = sc.nextFloat();
                System.out.println("Celsius = " + ((f - 32) * 5 / 9));
                break;
            default: System.out.println("Invalid");
        }
    }
}

//import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.C to F\n2.F to C");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter Celsius: ");
                float c = sc.nextFloat();
                System.out.println("Fahrenheit = " + ((c * 9 / 5) + 32));
                break;
            case 2:
                System.out.print("Enter Fahrenheit: ");
                float f = sc.nextFloat();
                System.out.println("Celsius = " + ((f - 32) * 5 / 9));
                break;
            default: System.out.println("Invalid");
        }
    }
}

//import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.C to F\n2.F to C");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter Celsius: ");
                float c = sc.nextFloat();
                System.out.println("Fahrenheit = " + ((c * 9 / 5) + 32));
                break;
            case 2:
                System.out.print("Enter Fahrenheit: ");
                float f = sc.nextFloat();
                System.out.println("Celsius = " + ((f - 32) * 5 / 9));
                break;
            default: System.out.println("Invalid");
        }
    }
}
  
        