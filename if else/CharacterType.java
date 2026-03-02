import java.util.Scanner;

public class CharacterType {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Character:");
        char ch=sc.next().charAt(0);

        switch(Character.toLowerCase(ch)){
            case'a':case'e':case 'i':case 'o':case 'u':
            System.out.println("Vowel");
            break;
            default:
                if(Character.isLetter(ch))
                    System.out.println("Consonant");
                else
                    System.out.println("Special Character");
        }
    }
}

//import java.util.Scanner;

public class CharacterType {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Character:");
        char ch=sc.next().charAt(0);

        switch(Character.toLowerCase(ch)){
            case'a':case'e':case 'i':case 'o':case 'u':
            System.out.println("Vowel");
            break;
            default:
                if(Character.isLetter(ch))
                    System.out.println("Consonant");
                else
                    System.out.println("Special Character");
        }
    }
}



//import java.util.Scanner;

public class CharacterType {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Character:");
        char ch=sc.next().charAt(0);

        switch(Character.toLowerCase(ch)){
            case'a':case'e':case 'i':case 'o':case 'u':
            System.out.println("Vowel");
            break;
            default:
                if(Character.isLetter(ch))
                    System.out.println("Consonant");
                else
                    System.out.println("Special Character");
        }
    }
}

