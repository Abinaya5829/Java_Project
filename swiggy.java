import java.util.Scanner;

class Swiggy{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] argss)throws Exception
    {
        System.out.println("\t\t\tSwiggy");
        System.out.println("---Hotels---");
        System.out.println("1.Buhari\n2.A2B\n3.Amma Canteen");
        System.out.print("Enter the hotel: ");
        int foods = sc.nextInt();
        System.out.println("processing....");
        Thread.sleep(3000);
        switch(foods){
            case 1 -> {
                System.out.println("Greetings from Buhari");
                Thread.sleep(2000);
                System.out.println("---Menu---");
                System.out.println("1.Chicken Briyani\n2.Mutton Briyani\n3.Prawn Briyani");
                System.out.print("Enter the food name: ");
                int menu =sc.nextInt();
                System.out.println("processing....");
                Thread.sleep(2000);
                switch(menu){
                    case 1 -> {
                        System.out.println("You select the Chicken Briyani"); 
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 170;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        double bill = qty*price;
                        System.out.println("Chicken briyani: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }


                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }

                    }
                    case 2 -> {
                        System.out.println("You select the Mutton Briyani");
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 290;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        System.out.println("Mutton briyani: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        double bill = qty*price;
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }


                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }
                    }
                    case 3 -> {
                        System.out.println("You select the Prawn Briyani");
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 150;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        System.out.println("Prawn Briyani: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        double bill = qty*price;
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }


                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }
                    }           
                    default -> {
                        System.out.println("out of menu");
                    }
                }
            } 
            case 2 -> {
                System.out.println("Greetings from A2B");
                Thread.sleep(2000);
                System.out.println("---Menu---");
                System.out.println("1.Dosa\n2.Idly\n3.Poori");
                System.out.print("Enter the food name: ");
                int menu =sc.nextInt();
                System.out.println("processing....");
                Thread.sleep(2000);
                switch(menu){
                    case 1 -> {
                        System.out.println("You select the Dosa");
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 50;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        System.out.println("Dosa: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        double bill = qty*price;
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }


                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }
                    }
                    case 2 -> {
                        System.out.println("You select the Idly");
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 20;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        System.out.println("Idly: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        double bill = qty*price;
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }


                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }
                    }
                    case 3 -> {
                        System.out.println("You select the Poori");
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 70;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        System.out.println("Poori: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        double bill = qty*price;
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }


                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }
                    }
                    default -> {
                        System.out.println("out of menu");
                    }
                }
            }
            case 3 -> {
                System.out.println("Greetings from Amma Canteen");
                Thread.sleep(2000);
                System.out.println("---Menu---");
                System.out.println("1.Sambar Rice\n2.Curd Rice\n3.Tomato Rice");
                System.out.print("Enter the food name: ");
                int menu =sc.nextInt();
                System.out.println("processing....");
                Thread.sleep(2000);
                switch(menu){
                    case 1 -> {
                        System.out.println("You select the Sambar Rice");
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 70;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        System.out.println("Sambar Rice: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        double bill = qty*price;
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }


                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }
                    }
                    case 2 -> {
                        System.out.println("You select the Curd Rice");
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 30;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        System.out.println("Curd Rice: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        double bill = qty*price;
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }


                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }
                    }
                    case 3 -> {
                        System.out.println("You select the Tomato Rice");
                        System.out.print("Enter your food quantity: ");
                        int qty = sc.nextInt(); 
                        double price = 50;
                        System.out.println("Bill preparing....");
                        Thread.sleep(2000);
                        System.out.println("Tomato Rice: "+price);
                        System.out.println("Your bill is "+price+" * "+qty);
                        double bill = qty*price;
                        System.out.println("Your total bill amount is: "+bill);
                        System.out.println("1.Accept the bill\n2.Exit");
                        System.out.print("Select one : ");
                        int permission = sc.nextInt();
                        switch(permission){
                            case 1 -> {
                                System.out.println("--Payment Mode--");
                                System.out.println("1.G-pay\n2.Paytm");
                                System.out.print("Select one : ");
                                int payment = sc.nextInt();
                                switch(payment){
                                    case 1 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }
                                    case 2 -> {
                                        System.out.print("Enter the total bill amount:");
                                        double bill_amount = sc.nextDouble();
                                        if(bill_amount == bill){
                                            System.out.print("Your otp is: ");
                                            Thread.sleep(3000);
                                            int sys_otp = (int)(Math.random()*9999+9999);
                                            System.out.println(sys_otp);
                                            System.out.print("Enter the otp: ");
                                            int otp = sc.nextInt();
                                            System.out.println("Validating....");
                                            Thread.sleep(3000);
                                            if(otp == sys_otp){
                                                System.out.println("Your Payment is done.Your order is placed");
                                            }
                                            else{
                                                System.out.println("Your otp is not matching. payment fail.");
                                            }
                                        }
                                        else{
                                            System.out.println("You enter the wrong amount.Please check again!");
                                        }
                                    }

                                }

                            }
                            case 2 ->{
                                System.out.println("\t\t\t-thankyou Welcome");
                            }
                        }
                    }
                    default -> {
                        System.out.println("out of menu");
                    }
                }
            }
        }
    }
}