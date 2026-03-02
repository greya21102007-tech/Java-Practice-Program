import java.util.Scanner;

public class characterCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);
        
        switch (Character.isUpperCase(ch) ? 1 : 0) {
            case 1: System.out.println("Uppercase Letter"); break;
            case 0:
              switch (Character.isLowerCase(ch) ? 1 : 0) {
                case 1: System.out.println("Lowercase Letter"); break;
                default: System.out.println("Not a Letter");
            }
        }
    }
}

//import java.util.Scanner;

public class characterCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);
        
        switch (Character.isUpperCase(ch) ? 1 : 0) {
            case 1: System.out.println("Uppercase Letter"); break;
            case 0:
              switch (Character.isLowerCase(ch) ? 1 : 0) {
                case 1: System.out.println("Lowercase Letter"); break;
                default: System.out.println("Not a Letter");
            }
        }
    }
}

//import java.util.Scanner;

public class characterCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);
        
        switch (Character.isUpperCase(ch) ? 1 : 0) {
            case 1: System.out.println("Uppercase Letter"); break;
            case 0:
              switch (Character.isLowerCase(ch) ? 1 : 0) {
                case 1: System.out.println("Lowercase Letter"); break;
                default: System.out.println("Not a Letter");
            }
        }
    }
}
