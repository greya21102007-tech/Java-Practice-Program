import java.util.Scanner;

public class BasicATM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int balance=1000;

        System.out.println("1.Deposit 2.Withdraw 3.Check Balance");
        int ch=sc.nextInt();

        switch(ch){
            case 1:
                System.out.print("Enter amount:");
                int dep=sc.nextInt();
                balance+=dep;
                System.out.println("New Balance="+balance);
                break;
            
            case 2:
                System.out.print("Enter amount:");
                int wd=sc.nextInt();
                if(wd<=balance){
                  balance-=wd;
                  System.out.println("Remaining="+balance);
                }else{
                    System.out.println("Insufficient");
                }
                break;

                case 3:
                    System.out.println("Balance="+balance);
                    break;
                default:
                    System.out.println("InValid");
                }
                

        }
    }

//import java.util.Scanner;

public class BasicATM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int balance=1000;

        System.out.println("1.Deposit 2.Withdraw 3.Check Balance");
        int ch=sc.nextInt();

        switch(ch){
            case 1:
                System.out.print("Enter amount:");
                int dep=sc.nextInt();
                balance+=dep;
                System.out.println("New Balance="+balance);
                break;
            
            case 2:
                System.out.print("Enter amount:");
                int wd=sc.nextInt();
                if(wd<=balance){
                  balance-=wd;
                  System.out.println("Remaining="+balance);
                }else{
                    System.out.println("Insufficient");
                }
                break;

                case 3:
                    System.out.println("Balance="+balance);
                    break;
                default:
                    System.out.println("InValid");
                }
                

        }
    }


//import java.util.Scanner;

public class BasicATM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int balance=1000;

        System.out.println("1.Deposit 2.Withdraw 3.Check Balance");
        int ch=sc.nextInt();

        switch(ch){
            case 1:
                System.out.print("Enter amount:");
                int dep=sc.nextInt();
                balance+=dep;
                System.out.println("New Balance="+balance);
                break;
            
            case 2:
                System.out.print("Enter amount:");
                int wd=sc.nextInt();
                if(wd<=balance){
                  balance-=wd;
                  System.out.println("Remaining="+balance);
                }else{
                    System.out.println("Insufficient");
                }
                break;

                case 3:
                    System.out.println("Balance="+balance);
                    break;
                default:
                    System.out.println("InValid");
                }
                

        }
    }
    
