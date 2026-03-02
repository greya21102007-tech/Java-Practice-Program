import java.util.Scanner;

public class TriangleType {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Sides:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        if(a+b>c&&b+c>a&&c+a>b){
            switch((a==b&&b==c)?1:0){
                case 1:System.out.println("Equilateral");break;
                case 0:
                    switch((a==b||b==c||c==a)?1:0){
                        case 1:System.out.println("Isosceles");break;
                        default:System.out.println("Scalene");
                    }

            }
        }else{
            System.out.println("Invalid triangle");
        }
    }
    
}

//import java.util.Scanner;

public class TriangleType {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Sides:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        if(a+b>c&&b+c>a&&c+a>b){
            switch((a==b&&b==c)?1:0){
                case 1:System.out.println("Equilateral");break;
                case 0:
                    switch((a==b||b==c||c==a)?1:0){
                        case 1:System.out.println("Isosceles");break;
                        default:System.out.println("Scalene");
                    
                    }

            }
        }else{
            System.out.println("Invalid triangle");
        }
    }
    
}


//import java.util.Scanner;

public class TriangleType {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Sides:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        if(a+b>c&&b+c>a&&c+a>b){
            switch((a==b&&b==c)?1:0){
                case 1:System.out.println("Equilateral");break;
                case 0:
                    switch((a==b||b==c||c==a)?1:0){
                        case 1:System.out.println("Isosceles");break;
                        default:System.out.println("Scalene");
                    }
            }
        }else{
            System.out.println("Invalid triangle");
        }
    }
    
}