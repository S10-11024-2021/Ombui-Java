Reg No:S10-11024-2021
Name  :Felix Ombui



public class LibraryFineCalculation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        // Get inputs from user
        System.out.print("Enter Book ID: ");
        String bookID = scanner.nextLine();
        
        System.out.print("Enter Due Date (yyyy-mm-dd): ");
        String dueDateStr = scanner.nextLine();
        LocalDate dueDate = LocalDate.parse(dueDateStr, formatter);
        
        System.out.print("Enter Return Date (yyyy-mm-dd): ");
        String returnDateStr = scanner.nextLine();
        LocalDate returnDate = LocalDate.parse(returnDateStr, formatter);
        
        // Calculate days overdue
        long daysOverdue = ChronoUnit.DAYS.between(dueDate, returnDate);
        
        // Ensure daysOverdue is not negative (book returned on time or early)
        if (daysOverdue < 0) {
            daysOverdue = 0;
        }
        
        // Calculate fine rate and fine amount using if-else statements
        double fineRate;
        double fineAmount;
        
        if (daysOverdue <= 7) {
            fineRate = 20.0;
        } else if (daysOverdue <= 14) {
            fineRate = 50.0;
        } else {
            fineRate = 100.0;
        }
        
        fineAmount = daysOverdue * fineRate;
        
        // Display results
        System.out.println("\n--- Library Fine Calculation Results ---");
        System.out.println("Book ID: " + bookID);
        System.out.println("Due Date: " + dueDate);
        System.out.println("Return Date: " + returnDate);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.println("Fine Rate: Ksh " + fineRate + " per day");
        System.out.println("Fine Amount: Ksh " + fineAmount);
        
        scanner.close();
    }
}