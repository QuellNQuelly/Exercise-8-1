import java.text.NumberFormat;

public class MonthSalesApp {

    public static void main(String[] args) {
        System.out.println("Monthly Sales\n");
        
        // declare monthNames and monthSales arrays
        String[] monthNames = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };

        double[] monthSales = {
            1200.50, 1500.75, 1784.59, 1100.00, 1950.25, 2100.10,
            1890.00, 2200.45, 3279.62, 2500.00, 2700.30, 3000.00
        };

        // get currency formatting
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        
        // get one or more months
        String choice = "y";
        while (choice.equalsIgnoreCase("y")) {
            // get the input from the user
            int monthNumber = Console.getInt("Enter month number: ");
            
            // validate input
            if (monthNumber < 1 || monthNumber > 12) {
                Console.displayLine("Invalid month number. Try again.");
                continue;                
            }
            
            // get the index number for the month
            // and display the month name and sales
            int index = monthNumber - 1;

            String month = monthNames[index];
            double sales = monthSales[index];

            Console.displayLine("Sales for " + month + ": " + currency.format(sales));

            // check if the user wants to continue
            choice = Console.getString("Continue? (y/n): ");
            Console.displayLine();
        }
        
        // display the total sales for the year
        double total = 0;

        for (double sale : monthSales) {
            total += sale;
        }

        Console.displayLine("Yearly sales: " + currency.format(total));
        
        Console.displayLine();
    }    
}