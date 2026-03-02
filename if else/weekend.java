import java.util.Scanner;

public class weekend {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter day(1-7):");

        int d=sc.nextInt();

        switch(d){
            case 1:
            case 7:System.out.println("Weekend");break;
            case 2:case 3:case 4:case 5:case 6:
                System.out.println("Weekday");break;
            default:System.out.println("Invalid day");
        }
    }
    
}


//import java.util.Scanner;

public class weekend{
    public static void main(String[]args){
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter day(1-7):");

       int d=sc.nextInt();

       switch(d){
        case 1:
        case 7:System.out.println("Weekend");break;
        case 2:case 3:case 4:case 5: case 6:
            System.out.println("Weekday");break;
        default:System.out.println("Invalid day");
       }
    }
}

//import java.util.Scanner;

public class weekend{
    public static void main(String[]args){
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter day(1-7):");
       int d=sc.nextInt();

       switch(d){
        case 1:
        case 7:System.out.println("Weekend");break;
        case 2:case 3:case 4:case 5: case 6:
            System.out.println("Weekday");break;
        default:System.out.println("Invalid day");
       }
    }
}