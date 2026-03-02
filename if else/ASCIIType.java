import java.util.Scanner;

public class ASCIIType {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter charater:");
        char ch=sc.next().charAt(0);

        if(Character.isDigit(ch)){
            System.out.println("Digit");
        }else if(Character.isLetter(ch)){
            System.out.println("Alphabet");
        }else{
           System.out.println("Special Character");
        }
        }
    
}

//import java.util.Scanner;

public class ASCIIType{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter character:")
        char ch=sc.next().charAt(0);

        if(Character.isDigit(ch)){
            System.out.println("Digit");
        }else if(Character.isLetter(ch)){
            System.out.println("Alphabet");
        }else{
            System.out.println("Special Character");
        }
    }
}


//import java.util.Scanner;

public class ASCIIType{
public static void main(String[]args){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter character:");
    char ch=sc.next().charAt(0);

    if(Character.isDigit(ch)){
        System.out.println("Digit");
    }else if(Character.isLetter(ch)){
        system.out.println("Alphabet");
    }else{
        System.out.println("Special Character");
    }

}
}