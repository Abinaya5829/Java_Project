import java.util.*;
class Marks{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args)throws Exception
    {
        System.out.print("Enter number of students: ");
        int size = sc.nextInt();
        
        int [] marks = new int[size];
        for(int i=0;i<marks.length;i++)
        {
            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }
        boolean flag = true;
        do
        {
            Thread.sleep(3000);
            System.out.println("\t\t****** STUDENT MARK MANAGEMENT ******");
            System.out.println("\t1.Display all marks\n\t2.Find highest mark\n\t3.Find lowest mark\n\t4.Calculate average\n\t5.Search for a mark\n\t6.Sort marks - Ascending\n\t7.Sort marks - Descending\n\t8.Count pass and fail\n\t9.Exit");
            
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch(choice)
            {
                case 1 -> System.out.println(Arrays.toString(marks));
                case 2 -> System.out.println("Highest Mark is: "+ highest(marks));
                case 3 -> System.out.println("Lowest Mark is: "+ lowest(marks));
                case 4 -> System.out.println("Average is: "+averageValue(marks));
                case 5 -> {
                    int result = search(marks);
        if(result != -1)
            System.out.println("Mark found at index: "+ result);
        else
            System.out.println("Mark not found");
        }
                case 6 -> System.out.println(Arrays.toString(ascending(marks)));
                case 7 -> System.out.println(Arrays.toString(descending(marks)));
                case 8 -> {
                    int pass = Pass(marks);
        int fail = marks.length - pass;
        System.out.println("Passed: " +pass);
        System.out.println("Failed: " +fail);
                }
                case 9 -> flag = false;
            }
        }
        while(flag);
        System.out.println("\t\t\tThank you-");    
    }


    public static int highest(int[] marks)
    {
        int largest = marks[0];
        for(int i=0;i<marks.length;i++)
        {
            if(marks[i]>largest)
                largest = marks[i];
        }
        return largest;
    }
    public static int lowest(int[] marks)
    {
        int smallest = marks[0];
        for(int i=0;i<marks.length;i++)
        {
            if(marks[i]<smallest)
                smallest = marks[i];
        }
        return smallest;
    }
    public static double averageValue(int[] marks)
    {
        double sum = 0;
        // int count = 0;
        for(int i=0;i<marks.length;i++)
        {
            sum += marks[i];
            // count ++;
        }
        double average = sum/marks.length;
        return average;
        
    }
    public static int search(int [] marks)
    {
        System.out.print("Enter the search mark: ");
        int search = sc.nextInt();
        for(int i=0;i<marks.length;i++)
        {
            if(marks[i]==search)
                return i;
                
        }
        return -1;
    }
    public static int[] ascending(int [] marks)
    {
        for(int i=0;i<marks.length-1;i++)
        {
            for(int j=0;j<marks.length-1;j++)
            {
                if(marks[j]>marks[j+1])
                {
                    int temp = marks[j];
                    marks[j] = marks[j+1];
                    marks[j+1] = temp;
                }
            }
        }
        return marks;
    }
    public static int[] descending(int [] marks)
    {
        for(int i=0;i<marks.length-1;i++)
        {
            for(int j=0;j<marks.length-1;j++)
            {
                if(marks[j]<marks[j+1])
                {
                    int temp = marks[j];
                    marks[j] = marks[j+1];
                    marks[j+1] = temp;
                }
            }
        }
        return marks;
    }
    public static int Pass(int [] marks)
    {
        int pass = 0;
        for(int i=0;i<marks.length;i++)
        {
            if(marks[i] > 35)
            {
                pass ++;
                
            }
        }
        return pass;
    }
}