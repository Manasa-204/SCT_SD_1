import java.util.*;

public class Task{
    
    public static void MenuC(double x){
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter your choice:");
        System.out.println("1.Fahrenheit \n2.Kelvin");
        int choice;
        choice=sc.nextInt();
        switch (choice) {
            case 1:
                ctof(x);
                break;
            case 2:
                ctok(x);
                break;
            default:
                System.out.println("Invalid option entered");
        }        
    }

    public static void MenuF(double x){
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter your choice:");
        System.out.println("1.Celsius \n2.Kelvin");
        int choice;
        choice=sc.nextInt();
        switch (choice) {
            case 1:
                ftoc(x);
                break;
            case 2:
                ftok(x);
                break;
            default:
                System.out.println("Invalid option entered");
        }
        
    }

    public static void MenuK(double x){
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter your choice:");
        System.out.println("1.Celsius \n2.Fahrenheit");
        int choice;
        choice=sc.nextInt();
        switch (choice) {
            case 1:
                ktoc(x);
                break;
            case 2:
                ktof(x);
                break;
            default:
                System.out.println("Invalid option entered");
        }
        
    }

    public static void ctof(double x){
        double c=x*(9.0/5)+32;
        System.out.println(" Temperature "+c+" F");
    }
    public static void ctok(double x){
        double c=x;
        double k=c+273.15;
        System.out.println(" Temperature "+k+" K");
    }
    public static void ftoc(double x){
        double f=x;
        double c=(f-32)*(5.0/9);
        System.out.println(" Temperature "+c+" C");
    }
    public static void ftok(double x){
        double f=x;
        double k=((f-32)/1.8)+273.15;
        System.out.println(" Temperature "+k+" K");
    }
    public static void ktoc(double x){
        double k=x;
        double c=k-273.15;
        System.out.println(" Temperature "+c+" C");
    }
    public static void ktof(double x){
        double k=x;
        double f=(k-273.15)*1.8+32;
        System.out.println(" Temperature "+f+" F");
    }

    
    public static void main (String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter temperature and scale (eg: 25 C , 77 F , 300 K):");
        double x=sc.nextDouble();
        String s=sc.next().toUpperCase();
        if(!(s.equals("C")||s.equals("F")||!s.equals("K"))){
            System.out.println("Invalid scale used , Use C,F,K");
        }
        if(s.equals("K")&& x<0){
            System.out.println("Kelvin can't be negative ");
        }
        switch (s) {
            case "C":
                MenuC(x);
                break;
            case "F":
                MenuF(x);
                break;
            case "K":
                MenuK(x);
                break;
            default:
                System.out.println("Invalid option entered");
        }        
    }
}