import java.util.Scanner;
class Calculator{
    static Scanner sc = new Scanner(System.in);
    public static double calc(double a,double b,int num)
    {
        switch(num){
            case 1 -> { 
                return a+b;}
            case 2 -> {
                return a-b;}
            case 3 -> {
                return a*b;}
            case 4 -> {
                return a/b;}
            default -> {
                return 0;}
        }
        

        
    }
    public static void main(String[] args)throws Exception
    {
        boolean flag = true;
        do
        {
        System.out.println("\t\t\t******Calculator*******");
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multification");
        System.out.println("4.Division");
        System.out.println("5.exit");
        System.out.print("Enter number: ");
        int num = sc.nextInt();

        if(num==5)
        {
            System.out.println("thankyou");
            break;
        }

        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.println("Result: "+calc(a,b,num));
        Thread.sleep(3000);
        }

        while(flag);
        

    }   
}