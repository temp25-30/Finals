import java.util.Scanner;

class program6{
    public static void run() {
        Scanner input = new Scanner(System.in);
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];

        while (true) {
            System.out.println("\n=== SHOPPING CART MENU ===");
            System.out.println("1. Add item");
            System.out.println("2. Remove quantity");
            System.out.println("3. View cart");
            System.out.println("4. Pay");
            System.out.println("5. Cancel");
            System.out.print("Choose an option (1-5): ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid option! Please enter 1 to 5.");
                input.next();
                continue;
            }
            int choice = input.nextInt();

            if (choice == 1) {
                displayProducts(names, prices, stock, cart);
                int prodIdx = selectProduct(input, names.length);
                int availableToAdd = stock[prodIdx] - cart[prodIdx];

                if (availableToAdd <= 0) {
                    System.out.println("No remaining stock available for " + names[prodIdx] + ".");
                    continue;
                }

                System.out.print("Enter quantity to add (1-" + availableToAdd + "): ");
                if (!input.hasNextInt()) {
                    System.out.println("Invalid quantity!");
                    input.next();
                    continue;
                }
                int qty = input.nextInt();

                if (qty < 1) {
                    System.out.println("Quantity must be at least 1.");
                } else if (qty > availableToAdd) {
                    System.out.println("Rejected! Only " + availableToAdd + " left available to add.");
                } else {
                    cart[prodIdx] += qty;
                    System.out.println("Added " + qty + " x " + names[prodIdx] + " to cart.");
                }

            } else if (choice == 2) {
                boolean hasItems = false;
                for (int qty : cart) {
                    if (qty > 0) {
                        hasItems = true;
                        break;
                    }
                }
                if (!hasItems) {
                    System.out.println("Your cart is currently empty.");
                    continue;
                }

                displayCart(names, prices, cart);
                int prodIdx = selectProduct(input, names.length);

                if (cart[prodIdx] == 0) {
                    System.out.println("That item is not in your cart.");
                    continue;
                }

                System.out.print("Enter quantity to remove (1-" + cart[prodIdx] + "): ");
                if (!input.hasNextInt()) {
                    System.out.println("Invalid quantity!");
                    input.next();
                    continue;
                }
                int qty = input.nextInt();

                if (qty < 1) {
                    System.out.println("Quantity must be at least 1.");
                } else if (qty > cart[prodIdx]) {
                    System.out.println("Rejected! You only have " + cart[prodIdx] + " in your cart.");
                } else {
                    cart[prodIdx] -= qty;
                    System.out.println("Removed " + qty + " x " + names[prodIdx] + " from cart.");
                }

            } else if (choice == 3) {
                displayCart(names, prices, cart);

            } else if (choice == 4) {
                int subtotalPesos = 0;
                for (int i = 0; i < names.length; i++) {
                    subtotalPesos += cart[i] * prices[i];
                }

                if (subtotalPesos == 0) {
                    System.out.println("Rejected! Cannot checkout an empty cart.");
                    continue;
                }

                // Task 3: Integer centavos calculation with half-up rounding for 10% discount
                long subtotalCentavos = subtotalPesos * 100L;
                long discountCentavos = 0;
                if (subtotalPesos >= 1000) {
                    discountCentavos = (subtotalCentavos * 10 + 50) / 100;
                }
                long finalTotalCentavos = subtotalCentavos - discountCentavos;

                System.out.printf("Subtotal: PHP %d.00%n", subtotalPesos);
                System.out.printf("Discount: PHP %d.%02d%n", discountCentavos / 100, discountCentavos % 100);
                System.out.printf("Total Due: PHP %d.%02d%n", finalTotalCentavos / 100, finalTotalCentavos % 100);

                System.out.print("Enter cash payment in whole pesos: ");
                if (!input.hasNextInt()) {
                    System.out.println("Invalid payment! Cart and stock remain unchanged.");
                    input.next();
                    continue;
                }
                int cashPesos = input.nextInt();
                long cashCentavos = cashPesos * 100L;

                if (cashCentavos < finalTotalCentavos) {
                    System.out.println("Rejected! Insufficient payment. Cart and stock remain unchanged.");
                    continue;
                }

                // Task 4: Deduct stock only after successful payment and print receipt
                for (int i = 0; i < names.length; i++) {
                    stock[i] -= cart[i];
                }
                long changeCentavos = cashCentavos - finalTotalCentavos;

                System.out.println("\n========== RECEIPT ==========");
                for (int i = 0; i < names.length; i++) {
                    if (cart[i] > 0) {
                        System.out.printf("%-10s x%-3d  PHP %d.00%n", names[i], cart[i], cart[i] * prices[i]);
                    }
                }
                System.out.println("-----------------------------");
                System.out.printf("Subtotal:        PHP %d.00%n", subtotalPesos);
                System.out.printf("Discount (10%%):  PHP %d.%02d%n", discountCentavos / 100, discountCentavos % 100);
                System.out.printf("Final Total:     PHP %d.%02d%n", finalTotalCentavos / 100, finalTotalCentavos % 100);
                System.out.printf("Cash Paid:       PHP %d.00%n", cashPesos);
                System.out.printf("Change:          PHP %d.%02d%n", changeCentavos / 100, changeCentavos % 100);
                System.out.println("=============================");
                break;

            } else if (choice == 5) {
                System.out.println("Sale cancelled. Stock remains unchanged.");
                break;

            } else {
                System.out.println("Invalid menu option! Please choose 1 to 5.");
            }
        }
    }

    private static void displayProducts(String[] names, int[] prices, int[] stock, int[] cart) {
        System.out.println("\nAvailable Products:");
        for (int i = 0; i < names.length; i++) {
            int remaining = stock[i] - cart[i];
            System.out.printf("%d. %-10s | Price: PHP %-4d | Stock: %d (Available to add: %d)%n",
                    (i + 1), names[i], prices[i], stock[i], remaining);
        }
    }

    private static int selectProduct(Scanner input, int count) {
        while (true) {
            System.out.print("Select product number (1-" + count + "): ");
            if (!input.hasNextInt()) {
                System.out.println("Invalid input! Enter a number from 1 to " + count + ".");
                input.next();
                continue;
            }
            int num = input.nextInt();
            if (num >= 1 && num <= count) {
                return num - 1;
            }
            System.out.println("Invalid product! Enter 1 to " + count + ".");
        }
    }

    private static void displayCart(String[] names, int[] prices, int[] cart) {
        System.out.println("\nCurrent Cart:");
        int subtotal = 0;
        boolean empty = true;
        for (int i = 0; i < names.length; i++) {
            if (cart[i] > 0) {
                int lineTotal = cart[i] * prices[i];
                subtotal += lineTotal;
                System.out.printf("%d. %-10s x%-3d = PHP %d%n", (i + 1), names[i], cart[i], lineTotal);
                empty = false;
            }
        }
        if (empty) {
            System.out.println("(Cart is empty)");
        } else {
            System.out.println("Current Subtotal: PHP " + subtotal);
        }
    }
}
class program5{
    public static void run() {
        Scanner input = new Scanner(System.in);
        int[][] temperatures = new int[3][4];

        // Task 1: Input each reading from -20 to 60 degrees Celsius
        for (int sensor = 0; sensor < 3; sensor++) {
            System.out.println("Enter readings for Sensor " + (sensor + 1) + ":");
            for (int period = 0; period < 4; period++) {
                while (true) {
                    System.out.print("  Period " + (period + 1) + " (-20 to 60 C): ");
                    if (!input.hasNextInt()) {
                        System.out.println("Invalid reading! Enter a whole number from -20 to 60.");
                        input.next();
                        continue;
                    }
                    int temp = input.nextInt();
                    if (temp >= -20 && temp <= 60) {
                        temperatures[sensor][period] = temp;
                        break;
                    } else {
                        System.out.println("Invalid reading! Temperature must be between -20 and 60.");
                    }
                }
            }
        }

        // Task 2: Calculate and display average temperature for each sensor
        System.out.println("\nAverage Temperatures:");
        for (int sensor = 0; sensor < 3; sensor++) {
            int sum = 0;
            for (int period = 0; period < 4; period++) {
                sum += temperatures[sensor][period];
            }
            double avg = (double) sum / 4;
            System.out.printf("Sensor %d: %.2f C%n", (sensor + 1), avg);
        }
// Task 3: Report every reading strictly greater than 35 with sensor and period numbers
    System.out.println("\nHigh Temperature Alerts (> 35 C):");
    boolean anyAlert = false;
    for (int sensor = 0; sensor < 3; sensor++) {
        for (int period = 0; period < 4; period++) {
            if (temperatures[sensor][period] > 35) {
            System.out.println("Alert: Sensor " + (sensor + 1) + ", Period " + (period + 1)
            + " -> " + temperatures[sensor][period] + " C");
            anyAlert = true;
            }
        }
    }
    if (!anyAlert) {
    System.out.println("None");
    }
//temperature and display all its locations
    int maxTemp = temperatures[0][0];
    for (int sensor = 0; sensor < 3; sensor++) {
        for (int period = 0; period < 4; period++) {
            if (temperatures[sensor][period] > maxTemp) {
            maxTemp = temperatures[sensor][period];
            }
        }
    } 
    System.out.print("\nMaximum Temperature (" + maxTemp + " C) found at: ");
    boolean first = true;
    for (int sensor = 0; sensor < 3; sensor++) {
        for (int period = 0; period < 4; period++) {
            if (temperatures[sensor][period] == maxTemp) {
                if (!first) {
                System.out.print(", ");
                }
            System.out.print("Sensor " + (sensor + 1) + " Period " + (period + 1));
            first = false;
            }
            }
        }
    System.out.println();
    }
}

class program4{
    public static void run() {
        Scanner input = new Scanner(System.in);
        int[][] seats = new int[4][5];
        int availableSeats = 20;

        while (true) {
            System.out.println("\nSeat Matrix (0 = Available, 1 = Booked):");
            displaySeats(seats);
            System.out.println("Available seats: " + availableSeats);

            System.out.println("\nMenu:");
            System.out.println("1. Book");
            System.out.println("2. Cancel");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");
            int choice = input.nextInt();

            if (choice == 4) {
                System.out.println("Exiting seat booking system.");
                break;
            } else if (choice == 3) {
                continue;
            } else if (choice == 1 || choice == 2) {
                int row;
                while (true) {
                    System.out.print("Enter row (1-4): ");
                    row = input.nextInt();
                    if (row >= 1 && row <= 4) {
                        break;
                    }
                    System.out.println("Invalid row! Please enter 1 to 4.");
                }

                int col;
                while (true) {
                    System.out.print("Enter column (1-5): ");
                    col = input.nextInt();
                    if (col >= 1 && col <= 5) {
                        break;
                    }
                    System.out.println("Invalid column! Please enter 1 to 5.");
                }

                int rIdx = row - 1;
                int cIdx = col - 1;

                if (choice == 1) {
                    if (seats[rIdx][cIdx] == 1) {
                        System.out.println("Error: Seat [" + row + "][" + col + "] is already booked.");
                    } else {
                        seats[rIdx][cIdx] = 1;
                        availableSeats--;
                        System.out.println("Seat [" + row + "][" + col + "] booked successfully.");
                    }
                } else {
                    if (seats[rIdx][cIdx] == 0) {
                        System.out.println("Error: Seat [" + row + "][" + col + "] is already empty.");
                    } else {
                        seats[rIdx][cIdx] = 0;
                        availableSeats++;
                        System.out.println("Booking for seat [" + row + "][" + col + "] cancelled.");
                    }
                }
            } else {
                System.out.println("Invalid menu option! Please choose 1 to 4.");
            }
        }
    }

    private static void displaySeats(int[][] seats) {
        System.out.println("     C1 C2 C3 C4 C5");
        for (int r = 0; r < seats.length; r++) {
            System.out.print("R" + (r + 1) + " | ");
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(" " + seats[r][c] + " ");
            }
            System.out.println();
        }
    }
}

class program3{
    public static void run() {
        Scanner input = new Scanner(System.in);
        int[][] sales = new int[3][5];
        for (int branch = 0; branch < 3; branch++) {
            System.out.println("Enter sales for Branch " + (branch + 1) + ":");
            for (int day = 0; day < 5; day++) {
                while (true) {
                    System.out.print("  Day " + (day + 1) + " (0 - 1000000): ");
                    int amount = input.nextInt();
                    if (amount >= 0 && amount <= 1000000) {
                        sales[branch][day] = amount;
                        break;
                    } else {
                        System.out.println("Invalid sales! Enter a value from 0 to 1000000.");
                    }
                }
            }
        }
        int[] branchTotals = new int[3];
        int[] dayTotals = new int[5];
        int grandTotal = 0;
        for (int branch = 0; branch < 3; branch++) {
            for (int day = 0; day < 5; day++) {
                int val = sales[branch][day];
                branchTotals[branch] += val;
                dayTotals[day] += val;
                grandTotal += val;
            }
        }
        System.out.println("\nBranch Totals:");
        for (int branch = 0; branch < 3; branch++) {
            System.out.println("Branch " + (branch + 1) + ": PHP " + branchTotals[branch]);
        }

        System.out.println("\nDay Totals:");
        for (int day = 0; day < 5; day++) {
            System.out.println("Day " + (day + 1) + ": PHP " + dayTotals[day]);
        }

        System.out.println("\nGrand Total: PHP " + grandTotal);
        int highestBranchTotal = branchTotals[0];
        for (int branch = 1; branch < 3; branch++) {
            if (branchTotals[branch] > highestBranchTotal) {
                highestBranchTotal = branchTotals[branch];
            }
        }

        System.out.print("Highest Branch Total (PHP " + highestBranchTotal + ") achieved by: ");
        boolean first = true;
        for (int branch = 0; branch < 3; branch++) {
            if (branchTotals[branch] == highestBranchTotal) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Branch " + (branch + 1));
                first = false;
            }
        }
        System.out.println();
    }
}

class program2{
    public static void run(){
        Scanner input = new Scanner(System.in);
        String[] prodNames = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4]; 
        int[] reorder = {5,10, 5, 2};
        int[] target = {20,30, 20, 10};
        
        for (int i = 0; i < prodNames.length; i++) {
            while (true){
                System.out.print(prodNames[i] + " (0-10000): ");
                int tempStock = input.nextInt();
                if (tempStock >= 0 && tempStock <= 10000) {
                    stock[i] = tempStock;
                    break;
                } else {
                    System.out.println("Error: Stock must be between 0 and 10000. Try again.");
                }
            }
        }
        
        System.out.println("");
        int[] order = new int[4]; 
        for(int i = 0; i < prodNames.length; i++){
            System.out.print(prodNames[i] + " stock: " + stock[i]);
            order[i] = target[i]-stock[i];
            if(stock[i]<=reorder[i]){
                System.out.println(" | " + "Order: " + order[i]);
            }
            else{
                System.out.println("");
            }
        }
        
        int totalStock = 0;
        int totalSuggestedOrd = 0;
        for(int i = 0; i < prodNames.length; i++){
            totalStock += stock[i];
            totalSuggestedOrd += order[i];
        }
        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalSuggestedOrd);
    }
}

class program1{
    public static void run(){
        Scanner input = new Scanner(System.in);
        int[] studentScores = new int[1];
        int total;
        while(true){
            System.out.print("Enter number of students(Maximum of 50): ");
            total = input.nextInt();
            if(total > 50){
                System.out.println("Too many students.");
            } else if(total < 1){
                System.out.println("Not enough students! Please enter at least 1.");
            } else {
                studentScores = new int[total];
                break;
            }            
        }
        
        System.out.println("\nEnter their scores:");
        for(int i = 0; i < studentScores.length; i++){
            int studentNo = i + 1;
            
            while(true) {
                System.out.print("Score of student:[" + studentNo + "]: ");
                int score = input.nextInt();
                
                if(score >= 0 && score <= 100) {
                    studentScores[i] = score;
                    break;
                } else {
                    System.out.println("Invalid score! Please enter a value from 0 to 100.");
                }
            }
        }
        
        //calculation
        int highest = studentScores[0];
        int lowest = studentScores[0];
        int sum = 0;
        int passingScores = 0;
        int failingScores = 0;
        
        //Use loop to compute statistics, passing, and failing scores
        for(int i = 0; i < studentScores.length; i++) {
            int currentScore = studentScores[i];
            sum += currentScore;
            
            if(currentScore > highest) {
                highest = currentScore;
            }
            if(currentScore < lowest) {
                lowest = currentScore;
            }
            
            if(currentScore >= 75) {
                passingScores++;
            } else {
                failingScores++;
            }
        } 
        double average = (double) sum / studentScores.length;
        
        // Display stats
        System.out.println("\n>>Exam Statistics<<");
        System.out.println("Students: " + total);
        System.out.printf("Average Score: %.2f\n", average);
        System.out.print("Highest Score: " + highest+" | ");
        System.out.println("Lowest Score: " + lowest);
        System.out.print("Passed: " + passingScores+" | ");
        System.out.println("Failed: " + failingScores);
        
        //Display all student numbers tied for the highest score
        System.out.print("Top student numbers: ");
        for(int i = 0; i < studentScores.length; i++) {
            if(studentScores[i] == highest) {
                System.out.print("[" + (i + 1) + "] ");
            }
        }
        System.out.println();

        input.close();       
    }
}

public class Week14_F_Activity_1_Java_Array {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int number;

        while (true) {
            System.out.print("Enter a number from 1 to 10: ");
            number = input.nextInt();

            if (number >= 1 && number <= 10) {
                break;
            } else {
                System.out.println("Invalid input! The number must be between 1 and 10.");
            }
        }
        switch(number) {
            case 1:
                program1.run();
                break;
            case 2:
                program2.run();
                break;
            case 3:
                program3.run();
                break;
            case 4:
                program4.run();
                break;
            case 5:
                program5.run();
                break;
            case 6:
                program6.run();
                break;
            default:
                break;
        }
        input.close();
    }
}
