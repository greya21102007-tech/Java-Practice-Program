import java.util.Scanner;

public class UnitConverter {
    
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("1.Km to M\n2.M to Km");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter km: ");
                float km = sc.nextFloat();
                System.out.println("Meters = " + (km * 1000));
                break;
            case 2:
                System.out.print("Enter meters: ");
                float m = sc.nextFloat();
                System.out.println("Km = " + (m / 1000));
                break;
            default: System.out.println("Invalid");
        }
    }

}

//import java.util.Scanner;

public class UnitConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("1.Km to M\n2.M to Km");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter km: ");
                float km = sc.nextFloat();
                System.out.println("Meters = " + (km * 1000));
                break;
            case 2:
                System.out.print("Enter meters: ");
                float m = sc.nextFloat();
                System.out.println("Km = " + (m / 1000));
                break;
            default: System.out.println("Invalid");
        }
    }

}

//import java.util.Scanner;

public class UnitConverter {
    
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("1.Km to M\n2.M to Km");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter km: ");
                float km = sc.nextFloat();
                System.out.println("Meters = " + (km * 1000));
                break;
            case 2:
                System.out.print("Enter meters: ");
                float m = sc.nextFloat();
                System.out.println("Km = " + (m / 1000));
                break;
            default: System.out.println("Invalid");
        }
    }

}

