import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        String pass="Hello";
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name: ");
        String user=sc.nextLine();
        System.out.println("Enter your password: ");
        String password=sc.nextLine();
        if (password==pass){
            System.out.println("Welcome back "+user);
        } else{
            System.out.println("Wrong username or password");
        }
        sc.close();

    }
    
}