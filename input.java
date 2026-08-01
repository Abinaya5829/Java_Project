import java.util.Scanner;
class Input{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("1.Factorial\n2.Palindrome\n3.PrimeNumber\n4.ArmstrongNumber\n5.DecimalToBinary\n6.BinaryToDecimal\n7.exit");
        System.out.println("Select the Input");
        int input = sc.nextInt();
        switch(input){
            case 1 -> 
            {
                System.out.println("The factorial");
                System.out.print("Enter the number: ");
                int number = sc.nextInt();
                int mul = 1;
                for(int i = number;i>=1;i--)
                    mul *= i;
                System.out.println("Result: "+mul);
            }
            case 2 -> 
            {
                System.out.println("The Palindrome");
                System.out.print("Enter the number: ");
                int number = sc.nextInt();
                int reverse = 0, temp = number;
                while(number>0)
                {
                    reverse = reverse*10 + number%10;
                    number /= 10;
                }
                if(temp == reverse)
                    System.out.println("It is palindrome");
                else
                    System.out.println("It is not a palindrome");
            }
            case 3 ->
            {
                System.out.println("The PrimeNumber");
                System.out.print("Enter the number: ");
                int number = sc.nextInt();
                int count = 0;
                for(int i = 1;i<=number;i++)
                {
                    if(number%i ==0)
                        count ++;
                }
                if(count == 2)
                    System.out.println("It is a prime number");
                else
                    System.out.println("It is not a prime number");
            }
            case 4 ->
            {
                System.out.println("The Armstrong Number");
                System.out.print("Enter the number: ");
                int number = sc.nextInt();
                int temp = number,count = 0,sum = 0;
                while(number>0)
                {
                    number /= 10;
                    count++;
                }
                number = temp;
                while(number > 0)
                {
                    int lastdigit = number %10;
                    int ans = 1;
                    for(int i=1;i<=count;i++)
                    {
                        ans = ans*lastdigit;
                    }
                    sum = sum+ans;
                    number /=10;
                }
                if(temp==sum)
                    System.out.println("It is Armstrong Number");
                else
                    System.out.println("It is not a Armstrong Number");
            }
            case 5 ->
            {
                  
            }
        }   
    }
}
