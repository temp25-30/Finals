import java.util.Scanner;
//program 10-------------------------------------------------------------------------------------
class program10{
 public static void run(){
 Scanner scanner = new Scanner(System.in);
    final int PRODUCTS = 3;
    final int DAYS = 7;

    int[] openingStock = {10, 15, 20};
    int[] stock = {10, 15, 20};
    int[] reorder = {5, 5, 5};
    int[] price = {100, 50, 25};

    int[][] received = new int[PRODUCTS][DAYS];
    int[][] demand = new int[PRODUCTS][DAYS];
    int[][] sold = new int[PRODUCTS][DAYS];
    int[][] closing = new int[PRODUCTS][DAYS];
    int[][] lost = new int[PRODUCTS][DAYS];

    for (int d = 0; d < DAYS; d++) {
        System.out.println("\n=== Day " + (d + 1) + " ===");
        for (int p = 0; p < PRODUCTS; p++) {
            System.out.println("Product " + (p + 1) + " (Current Stock: " + stock[p] + "):");

            int del = -1;
            while (del < 0 || del > 1000) {
                System.out.print("  Enter delivery received (0-1000): ");
                del = scanner.nextInt(); //products sent
                if (del < 0 || del > 1000) {
                    System.out.println("  Invalid input. Must be between 0 and 1000.");
                }
            }

            int dem = -1;
            while (dem < 0 || dem > 1000) {
                System.out.print("  Enter customer demand (0-1000): ");
                dem = scanner.nextInt(); //demand for products(people buying)
                if (dem < 0 || dem > 1000) {
                    System.out.println("  Invalid input. Must be between 0 and 1000.");
                }
            }

            received[p][d] = del;
            demand[p][d] = dem;

            int availableStock = stock[p] + del;
            int actualSold = Math.min(dem, availableStock);
            int lostSales = dem - actualSold;
            int closingStock = availableStock - actualSold;

            sold[p][d] = actualSold;
            lost[p][d] = lostSales;
            closing[p][d] = closingStock;
            stock[p] = closingStock;
        }
    }
    System.out.println("\n=======================================================\n" +
                    "              WEEKLY INVENTORY & SALES REPORT          \n" +
                    "=======================================================");

    System.out.println("\n--- Product Summary ---");
    System.out.printf("%-10s %-10s %-10s %-14s %-12s %-15s %-12s%n",
        "Product", "Sold", "Lost", "Revenue (PHP)", "Final Stock", "Stock Alert", "Audit Check");
    System.out.println("---------------------------------------------------------------------------------------");

    for (int p = 0; p < PRODUCTS; p++) {
        int totalSold = 0;
        int totalLost = 0;
        int totalReceived = 0;

        for (int d = 0; d < DAYS; d++) {
            totalSold += sold[p][d];
            totalLost += lost[p][d];
            totalReceived += received[p][d];
        }

        int productRevenue = totalSold * price[p];
        int finalStock = closing[p][DAYS - 1];
        String alertStatus = (finalStock <= reorder[p]) ? "LOW STOCK!" : "OK";

        int expectedClosing = openingStock[p] + totalReceived - totalSold;
        String auditStatus = (expectedClosing == finalStock) ? "VERIFIED" : "MISMATCH";

        System.out.printf("Product %-2d %-10d %-10d %-14d %-12d %-15s %-12s%n",
            (p + 1), totalSold, totalLost, productRevenue, finalStock, alertStatus, auditStatus);
    }

    int[] dailyRevenue = new int[DAYS];
    int maxRevenue = 0;

    System.out.println("\n--- Daily Revenue ---");
    for (int d = 0; d < DAYS; d++) {
        int rev = 0;
        for (int p = 0; p < PRODUCTS; p++) {
            rev += sold[p][d] * price[p];
        }
        dailyRevenue[d] = rev;
        if (rev > maxRevenue) {
            maxRevenue = rev;
        }
        System.out.printf("Day %d: PHP %d%n", (d + 1), dailyRevenue[d]);
    }

    System.out.print("\nDay(s) with Highest Revenue (PHP " + maxRevenue + "): ");
    boolean firstPrinted = true;
    for (int d = 0; d < DAYS; d++) {
        if (dailyRevenue[d] == maxRevenue) {
            if (!firstPrinted) { //checks if its the first day
                System.out.print(", ");
            }
            System.out.print("Day " + (d + 1));
            firstPrinted = false;
        }
    }
    System.out.println();

    scanner.close();
  }
}
//program 9-------------------------------------------------------------------------------------
class program9{
  public static void run(){
    Scanner scanner = new Scanner(System.in);
       int[][] seats = new int[5][8];
        int nextBookingId = 1;
        boolean running = true;

        while (running) {
            System.out.println("\n=== Theater Reservation System ===");
            System.out.println("1. Book Group Seats");
            System.out.println("2. Cancel Reservation by Booking ID");
            System.out.println("3. Display Seating Chart");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter group size (1 to 8): ");
                    int groupSize = scanner.nextInt();

                    if (groupSize < 1 || groupSize > 8) {
                        System.out.println("Booking rejected: Group size must be between 1 and 8.");
                        break;
                    }

                    //Row-first, left-to-right search for contiguous free block
                    int foundRow = -1;
                    int startCol = -1;

                    for (int r = 0; r < seats.length; r++) {
                        int consecutiveFree = 0;
                        for (int c = 0; c < seats[r].length; c++) {
                            if (seats[r][c] == 0) {
                                consecutiveFree++;
                                if (consecutiveFree == groupSize) 
                                //if the needed consecutive amount of free seats are found then assign the row and the column then break
                                    foundRow = r;
                                    startCol = c - groupSize + 1;
                                    break;
                                }
                            } else {
                                consecutiveFree = 0; // Reset count if an occupied seat is hit
                            }
                        }
                        if (foundRow != -1) {
                            break; // Stop searching once the first valid block is found
                        }
                    }

                    //Assign booking ID only after finding enough consecutive seats
                    if (foundRow != -1) {
                        for (int c = startCol; c < startCol + groupSize; c++) {
                            seats[foundRow][c] = nextBookingId;
                        }
                        System.out.printf("Booking confirmed! ID: %d | Row %d, Seats %d to %d%n",
                            nextBookingId, (foundRow + 1), (startCol + 1), (startCol + groupSize));
                        nextBookingId++; //increment id number
                        displaySeats(seats);
                    } else {
                     //no available seats found
                        System.out.println("Booking failed: No contiguous block of " + groupSize + " seats available.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Booking ID to cancel: ");
                    int cancelId = scanner.nextInt();

                    if (cancelId <= 0) {
                        System.out.println("Cancellation rejected: Booking ID must be a positive number.");
                        break;
                    }

                    //cancel every seat matching the requested ID
                    int freedCount = 0;
                    for (int r = 0; r < seats.length; r++) {
                        for (int c = 0; c < seats[r].length; c++) {
                            if (seats[r][c] == cancelId) {
                                seats[r][c] = 0;
                                freedCount++;
                            }
                        }
                    }

                    if (freedCount > 0) {
                        System.out.println("Reservation ID " + cancelId + " cancelled (" + freedCount + " seat(s) freed).");
                        displaySeats(seats);
                    } else {
                        System.out.println("Cancellation rejected: Unknown or already cancelled Booking ID.");
                    }
                    break;

                case 3:
                    displaySeats(seats);
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    // Helper method to display the 5x8 seating grid and available seat count
    public static void displaySeats(int[][] seats) {
        int availableCount = 0;

        System.out.println("\nCurrent Seating Chart (0 = Available, # = Booking ID):");
        System.out.println("       S1  S2  S3  S4  S5  S6  S7  S8");
        System.out.println("---------------------------------------");

        for (int r = 0; r < seats.length; r++) {
            System.out.printf("Row %d: ", (r + 1));
            for (int c = 0; c < seats[r].length; c++) {
                System.out.printf("%2d  ", seats[r][c]);
                if (seats[r][c] == 0) {
                    availableCount++;
                }
            }
            System.out.println();
        }
        System.out.println("---------------------------------------");
        System.out.println("Total Available Seats: " + availableCount + " / 40");
  }
}
//program 8-------------------------------------------------------------------------------------
class program8{
  public static void run(){
  Scanner scanner = new Scanner(System.in);
        //Input number of students (2 to 10)
        int n = 0;
        while (n < 2 || n > 10) {
            System.out.print("Enter number of students (2 to 10): ");
            n = scanner.nextInt();
            if (n < 2 || n > 10) {
                System.out.println("Invalid count. Please enter a number between 2 and 10.");
            }
        }

        int[][] marks = new int[n][4];
        double[] average = new double[n];
        int[] order = new int[n];
        boolean[] qualified = new boolean[n];

        // subject scores
        for (int i = 0; i < n; i++) {
            order[i] = i; // Initialize index array
            System.out.println("\nEnter 4 subject scores (0-100) for Student " + (i + 1) + ":");
            for (int j = 0; j < 4; j++) {
                int score = -1;
                while (score < 0 || score > 100) {
                    System.out.print("  Subject " + (j + 1) + ": ");
                    score = scanner.nextInt();
                    if (score < 0 || score > 100) {
                        System.out.println("  Invalid score. Enter a value from 0 to 100.");
                    }
                }
                marks[i][j] = score;
            }
        }

        //student averages and if passed
        for (int i = 0; i < n; i++) {
            int sum = 0;
            boolean allSubjectsPassed = true;

            for (int j = 0; j < 4; j++) {
                sum += marks[i][j];
                if (marks[i][j] < 60) {
                    allSubjectsPassed = false;
                }
            }

            average[i] = sum / 4.0;
            qualified[i] = (average[i] >= 75.0) && allSubjectsPassed;
        }

        //compute each subject average and find subjects tied for lowest
        double[] subjectAvg = new double[4];
        double lowestSubjectAvg = Double.MAX_VALUE;

        for (int j = 0; j < 4; j++) {
            int subSum = 0;
            for (int i = 0; i < n; i++) {
                subSum += marks[i][j];
            }
            subjectAvg[j] = (double) subSum / n;
            if (subjectAvg[j] < lowestSubjectAvg) {
                lowestSubjectAvg = subjectAvg[j];
            }
        }

        //sort by descending student average
        // Using Bubble Sort so original rows in 'marks' and 'average' remain untouched
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (average[order[j]] < average[order[j + 1]]) {
                    int temp = order[j];
                    order[j] = order[j + 1];
                    order[j + 1] = temp;
                }
            }
        }

        //display results

        // 1. Ranked Student Summary with Competition Ranking (1, 1, 3)
        System.out.println("\n=== Student Performance & Rankings ===");
        System.out.printf("%-6s %-10s %-18s %-10s %-15s%n", "Rank", "Student", "Scores", "Average", "Status");
        System.out.println("---------------------------------------------------------------");

        int currentRank = 1;
        for (int i = 0; i < n; i++) {
            int studentIdx = order[i];

            // Update rank only if current average is strictly lower than the previous one
            if (i > 0 && Math.abs(average[studentIdx] - average[order[i - 1]]) > 1e-9) {
                currentRank = i + 1;
            }

            String scoresStr = marks[studentIdx][0] + ", " + marks[studentIdx][1] + ", "
                             + marks[studentIdx][2] + ", " + marks[studentIdx][3];
            String statusStr = qualified[studentIdx] ? "Qualified" : "Not Qualified";

            System.out.printf("%-6d Student %-2d %-18s %-10.2f %-15s%n",
                currentRank, (studentIdx + 1), scoresStr, average[studentIdx], statusStr);
        }

        //subject Averages & Support Identification
        System.out.println("\n=== Subject Averages ===");
        for (int j = 0; j < 4; j++) {
            System.out.printf("Subject %d: %.2f%n", (j + 1), subjectAvg[j]);
        }

        System.out.print("Subject(s) requiring support (lowest average " + String.format("%.2f", lowestSubjectAvg) + "): ");
        boolean firstPrinted = true;
        for (int j = 0; j < 4; j++) {
            if (Math.abs(subjectAvg[j] - lowestSubjectAvg) < 1e-9) {
                if (!firstPrinted) {
                    System.out.print(", ");
                }
                System.out.print("Subject " + (j + 1));
                firstPrinted = false;
            }
        }
        System.out.println();

        scanner.close();
    }
}
//program 7-------------------------------------------------------------------------------------
class program7{
  public static void run(){
  Scanner scanner = new Scanner(System.in);
      int[][] stock = {
          {20, 30, 40, 50}, // Warehouse 1
          {15, 25, 35, 45}, // Warehouse 2
          {10, 20, 30, 40}  // Warehouse 3
      };
      int[][] history = new int[50][4];
      int historyCount = 0;

      //initial stock matrix and product totals across warehouses
      displayStockAndTotals(stock);

      boolean running = true;
      while (running) {
          System.out.println("\n--- Warehouse Stock Transfer Menu ---\n" +
                            "1. Transfer Stock\n" +
                            "2. Display Stock & Product Totals\n" +
                            "3. Show Transfer History\n" +
                            "4. Exit\n" +
                            "Select an option: ");

          int choice = scanner.nextInt();

          switch (choice) {
              case 1:
                  System.out.print("Enter Source Warehouse (1-3): ");
                  int src = scanner.nextInt();
                  System.out.print("Enter Destination Warehouse (1-3): ");
                  int dest = scanner.nextInt();
                  System.out.print("Enter Product Number (1-4): ");
                  int prod = scanner.nextInt();
                  System.out.print("Enter Quantity to Transfer: ");
                  int qty = scanner.nextInt();

                  // Convert 1-based user input to 0-based array indexes
                  int srcIdx = src - 1;
                  int destIdx = dest - 1;
                  int prodIdx = prod - 1;

                  if (src < 1 || src > 3 || dest < 1 || dest > 3 || prod < 1 || prod > 4) {
                      System.out.println("Transfer rejected: Invalid warehouse or product number.");
                  } else if (src == dest) {
                      System.out.println("Transfer rejected: Source and destination warehouses must be different.");
                  } else if (qty <= 0) {
                      System.out.println("Transfer rejected: Quantity must be greater than 0.");
                  } else if (stock[srcIdx][prodIdx] < qty) {
                      System.out.println("Transfer rejected: Insufficient source stock (Available: " + stock[srcIdx][prodIdx] + ").");
                  } else if (stock[destIdx][prodIdx] + qty > 1000) {
                      System.out.println("Transfer rejected: Destination exceeds maximum capacity of 1000.");
                  } else if (historyCount >= 50) {
                      System.out.println("Transfer rejected: Audit history log is full (max 50 transfers).");
                  } else {
                      //transfer and record in history
                      stock[srcIdx][prodIdx] -= qty;
                      stock[destIdx][prodIdx] += qty;

                      history[historyCount][0] = src;
                      history[historyCount][1] = dest;
                      history[historyCount][2] = prod;
                      history[historyCount][3] = qty;
                      historyCount++;

                      System.out.println("Transfer successful! Audit trail updated.");
                      displayStockAndTotals(stock);
                  }
                  break;

              case 2:
                  displayStockAndTotals(stock);
                  break;

              case 3:
                  displayHistory(history, historyCount);
                  break;

              case 4:
                  running = false;
                  System.out.println("Exiting program.");
                  break;

              default:
                  System.out.println("Invalid option. Please try again.");
          }
      }
      scanner.close();
  }

  // Helper method to print stock matrix and column totals (1D array focus)
  public static void displayStockAndTotals(int[][] stock) {
      int[] productTotals = new int[4]; // 1D array to track column totals
      int grandTotal = 0;

      System.out.println("\nCurrent Stock Matrix:");
      System.out.println("             Prod 1 | Prod 2 | Prod 3 | Prod 4");
      System.out.println("----------------------------------------------");

      for (int w = 0; w < stock.length; w++) {
          System.out.printf("Warehouse %d: ", (w + 1));
          for (int p = 0; p < stock[w].length; p++) {
              System.out.printf("%6d | ", stock[w][p]);
              productTotals[p] += stock[w][p];
              grandTotal += stock[w][p];
          }
          System.out.println();
      }

      System.out.println("----------------------------------------------");
      System.out.print("Prod Totals: ");
      for (int p = 0; p < productTotals.length; p++) {
          System.out.printf("%6d | ", productTotals[p]);
      }
      System.out.println("\nCombined Total Stock Across All Warehouses: " + grandTotal);
  }

  // Helper method to print recorded transfers
  public static void displayHistory(int[][] history, int count) {
      System.out.println("\n--- Transfer Audit Trail (" + count + "/50) ---");
      if (count == 0) {
          System.out.println("No transfers recorded yet.");
          return;
      }
      for (int i = 0; i < count; i++) {
          System.out.printf("%d. Moved %d units of Product %d from Warehouse %d to Warehouse %d%n",
              (i + 1), history[i][3], history[i][2], history[i][0], history[i][1]);
      }
    }
}
//program 6-------------------------------------------------------------------------------------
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

                //integer centavos calculation with half-up rounding for 10% discount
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

                //Deduct stock only after successful payment and print receipt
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

//program 5-------------------------------------------------------------------------------------
class program5{
    public static void run() {
        Scanner input = new Scanner(System.in);
        int[][] temperatures = new int[3][4];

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

        System.out.println("\nAverage Temperatures:");
        for (int sensor = 0; sensor < 3; sensor++) {
            int sum = 0;
            for (int period = 0; period < 4; period++) {
                sum += temperatures[sensor][period];
            }
            double avg = (double) sum / 4;
            System.out.printf("Sensor %d: %.2f C%n", (sensor + 1), avg);
        }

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
   
    int maxTemp = temperatures[0][0];
    //returns highest temperature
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
//program 4-------------------------------------------------------------------------------------
class program4{
    public static void run() {
        Scanner input = new Scanner(System.in);
        int[][] seats = new int[4][5];
        int availableSeats = 20;

        while (true) {
            System.out.println("\nSeat Matrix (0 = Available, 1 = Booked):");
            displaySeats(seats);
            System.out.println("Available seats: " + availableSeats);

            System.out.println("\nMenu:\n" +
                                "1. Book\n" +
                                "2. Cancel\n" +
                                "3. Display\n" +
                                "4. Exit\n" +
                                "Choose an option (1-4): ");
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
//program 3-------------------------------------------------------------------------------------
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
        //sales stats
        for (int branch = 0; branch < 3; branch++) {
            for (int day = 0; day < 5; day++) {
                int val = sales[branch][day];
                branchTotals[branch] += val;
                dayTotals[day] += val;
                grandTotal += val;
            }
        }
        //display all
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

//program 2-------------------------------------------------------------------------------------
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
//program 1-------------------------------------------------------------------------------------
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
        
        //Display stats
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

//driver method-------------------------------------------------------------------------------------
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
            case 7:
                program7.run();
                break;
            case 8:
                program8.run();
                break;
            case 9:
                program9.run();
                break;
            case 10:
                program10.run();
                break;
            default:
                break;
        }
        input.close();
    }
}
