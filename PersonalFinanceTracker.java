package Level2;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;


public class PersonalFinanceTracker 
{
    //attributes:
    double amount;
    String category;
    String description;
    String date;
    ArrayList<PersonalFinanceTracker> expenses;
    
    //constructor:
    public PersonalFinanceTracker(double amount, String category, String description, String date)
    {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;  
    }
    
    //Getters & Setters
    public Double getMoneyAmount()
    {
        return amount;
    }
    
    public String getDescription()
    {
        return description;
    }
    
    public String getCategory()
    {
        return category;
    }
    
    public String getDate()
    {
        return date;
    }
    
    //Main Method
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        double myAmount;
        String category, description, date;

        //ArrayList
        ArrayList<PersonalFinanceTracker> expenses = new ArrayList<>();
        
        System.out.print("How many expenses, do you want to add? ");
        int num = input.nextInt();
        
        for (int g = 0; g < num; g++)
        {
            System.out.print("Enter Amount: R");
            myAmount = input.nextDouble();
            input.nextLine();
            
            System.out.print("Enter Expense Category: ");
            category = input.nextLine();
            
            System.out.print("Enter Date of Entry (dd/mm/yy): ");
            date = input.nextLine(); 
            
            System.out.print("Enter Amount Description: ");
            description = input.nextLine();
            
            if (category.isEmpty())
            {
                System.out.println("Category Must Not Be Empty!");
                System.out.print("Enter Expense Category: ");
                category = input.next();
            } else 
                if (date.isEmpty())
                {
                    System.out.println("Date Must Not Be Empty!"); 
                    System.out.print("Enter Date of Entry (dd/mm/yy): ");
                    date = input.next();
                }
              else 
                if (category.isEmpty() && date.isEmpty())
                {
                    System.out.println("Category And Date Must Not Be Empty!!");
                    System.out.print("Enter Expense Category: ");
                    category = input.next();
                    System.out.print("Enter Date of Entry (dd/mm/yy): ");
                    date = input.next();
                }
            
            //object created:
            PersonalFinanceTracker obj = new PersonalFinanceTracker(myAmount, category, description, date);
            expenses.add(new PersonalFinanceTracker(myAmount, category, description, date));
            
            //creating textfile:
            try (PrintWriter writeFile = new PrintWriter(new FileWriter("FinanceTracker.txt")))
            {
                writeFile.println("Personal Finance Tracker");
                writeFile.println("-----------------------------------------------");
                
                //writing into file: 
                for (PersonalFinanceTracker f : expenses)
                {
                    writeFile.println("\n Amount: R" + f.getMoneyAmount());
                    writeFile.println("\n Category: " + f.getCategory());
                    writeFile.println("\n Description: " + f.getDescription());
                    writeFile.println("\n Date Entered: " + f.getDate());
                    writeFile.println("-----------------------------------------------"
                                    + "-----------------------------------------------");
                } 
                
                //displaying all expenses
                writeFile.println("\r\n" + "All Expenses Above R300: ");
                for (PersonalFinanceTracker i : expenses)
                {
                    if (myAmount > 300)
                    {
                        writeFile.println("R" + i + "\r\n");
                    }
                }
                    
                writeFile.close();
            }
            catch (IOException e)
            {
                System.out.println("Couldnt write to file");
                e.printStackTrace();
            }
        }
    }
}

/* NOTES FOR FUTURE: 
   
   1. FileWriter creates a Writer that you can use to write to a file.
   2. FileReader class creates a Reader that you can use to read the contents of a file. 
   3. "\r\n" - adds a  newline 
   4. (FileWriter fw = new FileWriter("test.txt")) - to an existing file.
   5. (PrintWriter writeFile = new PrintWriter(new FileWriter("FinanceTracker.txt"))) - creates a new file

*/