import java.util.Scanner;

public class CheckLeapYear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter year:");
        int y=sc.nextInt();

        switch((y%400==0)||(y%4==0&&y%100!=0)?1:0){
            case 1:System.out.println("Leap year");break;
            case 0:System.out.println("Not Leap year");break;
        }

    }
    
}

//import java.util.Scanner;

public class CheckLeapYear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter year:");
        int y=sc.nextInt();

        switch((y%400==0)||(y%4==0&&y%100!=0)?1:0){
            case 1:System.out.println("Leap year");break;
            case 0:System.out.println("Not Leap year");break;
        }

    }
    
}

//import java.util.Scanner;

public class CheckLeapYear{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter year:");;
        int y=sc.nextInt();

        switch((y%400==0)||(y%4==0&&y%100!=0)?1:0){
            case 1:System.out.println("Leap Year");break;
            case 0:System.out.println("Not Leap Year");break;

        }
    }
}
