import java.util.Scanner;
class LogicMaster{
    static int db_uid;
    static long contact;
    static int db_pin;
    static boolean acc_exists;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args)throws Exception{
        boolean flag = true;
        do
        {
            System.out.println("\t\t\t----Logic Master-----");
            System.out.println("\t\t1.Sign up\n\t\t2.Log in\n\t\t3.Forgetten credentials\n\t\t4.Exit");
            System.out.print("Enter here: ");
            int choice = sc.nextInt();
            switch(choice)
            {
                case 1 -> SignUp();
                case 2 -> {boolean is_login_done = Login();
                    if(is_login_done)
                        home();
                }
                case 3 -> ForgettenCredentials();
                case 4 -> flag=false;
            }
        }
        while(flag);
        System.out.println("\t\t\t-Thank You");

    }
    public static void SignUp()throws Exception
    {
        System.out.print("Enter your user id: ");
        db_uid = sc.nextInt();
        System.out.print("Enter your contact: ");
        contact = sc.nextLong();
        System.out.print("Enter your pin: ");
        db_pin = sc.nextInt();
        acc_exists = true;
        System.out.println("\t\t\t SignUp Successfully");
        Thread.sleep(2000);

    }
    public static boolean Login()throws Exception
    {
        if(acc_exists)
        {
            System.out.print("Enter your user id: ");
            int user_id = sc.nextInt();
            System.out.print("Enter your pin: ");
            int user_pin = sc.nextInt();
            if(db_uid == user_id && db_pin == user_pin){
                System.out.println("\t\t\tLogin successfully");
                Thread.sleep(2000);
                return true;
            }
            else{
                System.out.println("\t\t\tinvalid credentials");
                return false;
            }
        }
        else{
            System.out.println("\t\tCreate account first!");
        }
        return false;   
    }
    public static void ForgettenCredentials()
    {
        System.out.print("Enter your registered contact: ");
        contact = sc.nextLong();
        int sys_otp = (int)(Math.random()*9999+9999);
        System.out.println("your otp is here: "+sys_otp);
        System.out.print("Enter your otp: ");
        int user_otp = sc.nextInt();
        if(sys_otp == user_otp){
            System.out.println("otp verified successfull");
            System.out.print("Enter your new Id: ");
            db_uid = sc.nextInt();
            System.out.print("Enter your new pin: ");
            db_pin = sc.nextInt();
            System.out.println("Credentials successfully changed");
            
        }
        else{
            System.out.println("invalid otp");   
        }
    }
    public static void home()throws Exception{
        boolean levels = true;
        do
        {
        System.out.println("\t\t\tWelcome to the levels");
        System.out.println("\t\t1.Easy\n\t\t2.Medium\n\t\t3.Hard\n\t\t4.exit");
        System.out.print("Enter here: ");
        int level = sc.nextInt();
        switch(level)
        {
            case 1 -> SimpleProgram();
            case 2 -> MediumProgram();
            case 3 -> HardProgram();
            case 4 -> levels = false;
        }
        }
        while(levels);
        System.out.println("Redirecting to previous page!");
        Thread.sleep(2000);

    }
    public static void SimpleProgram(){
        boolean flag = true;
        do{
            System.out.println("\t\t\twelcome to Simple Programs");
            System.out.println("\t\t1.Greatest of two numbers\n\t\t2.Odd or Even\n\t\t3.exit");
            System.out.print("Enter here: ");
            int choice = sc.nextInt();
            switch(choice)
            {
                case 1 -> {
                    System.out.println("The greatest of two number");
                    System.out.print("a: ");
                    int a = sc.nextInt();
                    System.out.print("b: ");
                    int b = sc.nextInt();
                    greatestOfTwoNumber(a,b);
                }
                case 2 ->{
                    System.out.println("Even OR Odd");
                    System.out.print("n: ");
                    int n = sc.nextInt();
                    evenOrOdd(n);
                }
                case 3 -> flag=false;
            }
        }
        while(flag);
    }
    public static void greatestOfTwoNumber(int a,int b){
        System.out.println(a>b?a+" a is the greatest":b+" b is the greatest");
        return ;
    }
    public static void evenOrOdd(int n){
        System.out.println(n%2==0?"it is even":"it is odd");
        return;
    }
    public static void MediumProgram(){
        boolean flag = true;
        do{
        System.out.println("\t\t\tWelcome to mid level");
        System.out.println("\t\t1.Factorial\n\t\t2.Natural Numbers\n\t\t3.exit");
        System.out.print("enter here: ");
        int num = sc.nextInt();
        switch(num)
        {
            case 1 -> {
                System.out.println("\t\t\tThe Factorial");
                System.out.print("Enter number: ");
                int number = sc.nextInt();
                FacNo(number);
            }
            case 2 -> {
                System.out.println("\t\t\tThe sum of N Natural Number");
                System.out.print("Enter number: ");
                int number = sc.nextInt();
                NatNum(number);
            }
            case 3 -> flag = false;
        }
        }
        while(flag);
    }
    public static int FacNo(int num){
        int mul = 1;
        for(int i=num;i>=1;i--)
            mul = mul*i;
        System.out.println("Result: "+mul);
        return mul;

    }
    public static int NatNum(int n){
        int sum = 0;
        for(int i=1;i<=n;i++)
            sum += i;
        System.out.println("Result: "+sum);
        return sum;
    }
    public static void HardProgram(){
        boolean flag = true;
        do
        {
            System.out.println("\t\t\tWelcome to the Hard level");
            System.out.println("\t\t1.Prime\n\t\t2.Palindrome\n\t\t3.exit");
            System.out.print("Enter here: ");
            int num = sc.nextInt();
            switch(num)
            {
                case 1 ->{
                    System.out.println("\t\t\tThe Prime Number");
                    System.out.print("Enter here: ");
                    int number = sc.nextInt();
                    prime(number);
                }
                case 2 ->{
                    System.out.println("\t\t\tThe Palindrome");
                    System.out.print("Enter here: ");
                    int number = sc.nextInt();
                    Palindrome(number);
                }
                case 3 -> flag = false;
            }
        }
        while(flag);
    }
    public static boolean prime(int number){
        int count = 0;
        if(number ==0 || number ==1){
            System.out.println("Result: Invalid");
            return false;
        }
        for(int i=2;i<=(int)(Math.sqrt(number));i++)
        {
            if(number%i == 0){
                System.out.println("Result: It's not a prime number");
                return false;
            }
        }
        System.out.println("Result: It is a prime number");
        return true;
    }
    public static void Palindrome(int number){
        int reverse = 0,temp = number;
        while(number > 0){
            reverse = reverse*10 + number%10;
            number/=10;
        }
        if(temp == reverse)
            System.out.println("Result: it is palindrome");
        else
            System.out.println("Result: it is not a palindrome");
        return;
    }
}