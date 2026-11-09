import java.util.Scanner;

public class CustomerTransactionManager {
    //checks if two amounts are in the wrong order
    static boolean shouldSwap(double a, double b, boolean ascending) {
        if (ascending) {
            return a > b;
        } else {
            return a < b;
        }
    }

    static void swap(int[] order, int i, int j) {
        int temp = order[i];
        order[i] = order[j];
        order[j] = temp;
    }

    //Bubble Sort
    static void bubbleSort(int[] order, double[] amounts, boolean ascending) {
        for (int i = 0; i < order.length - 1; i++) {
            for (int j = 0; j < order.length - 1 - i; j++) {

                if (shouldSwap(amounts[order[j]], amounts[order[j + 1]], ascending)) {
                    swap(order, j, j + 1);
                }
            }
        }
    }

    //Selection Sort
    static void selectionSort(int[] order, double[] amounts, boolean ascending) {

        for (int i = 0; i < order.length - 1; i++) {

            int selected = 1;

            for (int j = i + 1; j < order.length; j++) {

                if (ascending
                    ? amounts[order[j]] < amounts[order[selected]]
                    : amounts[order[j]] > amounts[order[selected]]) {
                     
                        selected = j;
                    }
            }

            swap(order, i, selected);

        }
    }

    //Insertion Sort
    static void insertionSort(int[] order, double[] amounts, boolean ascending) {

        for (int i = 1; i < order.length; i++) {

            int key = order[i];
            int j = i - 1;

            while (j >= 0 && shouldSwap(amounts[order[j]], amounts[key], ascending)) {

                order[j + 1] = order[j];
                j--;
            }
            
            order[j + 1] = key;
        }
    }

    // MERGE SORT
    static void mergeSort(int[] order, double[] amounts, boolean ascending) {

        if (order.length < 2) {
            return;
        }

        int mid = order.length / 2;

        int[] left = new int[mid];
        int[] right = new int[order.length - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = order[i];
        }

        for (int i = mid; i < order.length; i++) {
            right[i - mid] = order[i];
        }

        mergeSort(left, amounts, ascending);
        mergeSort(right, amounts, ascending);

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {

            if (ascending
                ? amounts[left[i]] <= amounts[right[j]]
                : amounts[left[i]] >= amounts[right[j]]) {

                order[k++] = left[i++];
            } else {
                order[k++] = right[j++];
            }
        }

        while (i < left.length) {
            order[k++] = left[i++];
        }

        while (j < right.length) {
            order[k++] = right[j++];
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of transactions: ");
        int count = scanner.nextInt();
        scanner.nextLine();

        // 1D and 2D Arrays
        String[] customerIds = new String[count];
        double[] transactionAmounts = new double[count];
        double[][] itemDetails = new double[count][3];

        // INPUT
        for (int i = 0; i < count; i++) {

            System.out.println("\n--- Customer " + (i + 1) + " ---");

            System.out.print("Enter Customer ID/Name: ");
            customerIds[i] = scanner.nextLine();

            System.out.print("Enter Total Transaction Amount: ");
            transactionAmounts[i] = scanner.nextDouble();

            System.out.println("Enter breakdown for 3 item categories:");

            for (int j = 0; j < 3; j++) {

                System.out.print("Category " + (j + 1) + " amount: ");
                itemDetails[i][j] = scanner.nextDouble();
            }

            scanner.nextLine();
        }

        // SORTING MENU
        System.out.println("\n===== SORTING ALGORITHM =====");
        System.out.println("[1] Bubble Sort");
        System.out.println("[2] Selection Sort");
        System.out.println("[3] Insertion Sort");
        System.out.println("[4] Merge Sort");

        System.out.print("Enter sorting algorithm: ");
        int sortChoice = scanner.nextInt();

        System.out.println("\n===== SORTING ORDER =====");
        System.out.println("[1] Ascending Order");
        System.out.println("[2] Descending Order");

        System.out.print("Enter choice (1 or 2): ");
        int direction = scanner.nextInt();

        boolean ascending = direction == 1;

        // Index array keeps customer data connected
        int[] order = new int[count];

        for (int i = 0; i < count; i++) {
            order[i] = i;
        }

        // EXECUTE SORTING ALGORITHM
        switch (sortChoice) {

            case 1:
                bubbleSort(order, transactionAmounts, ascending);
                break;

            case 2:
                selectionSort(order, transactionAmounts, ascending);
                break;

            case 3:
                insertionSort(order, transactionAmounts, ascending);
                break;

            case 4:
                mergeSort(order, transactionAmounts, ascending);
                break;

            default:
                System.out.println("Invalid sorting algorithm.");
                scanner.close();
                return;
        }

        // DISPLAY SORTED SUMMARY
        System.out.println("\n===== SORTED CUSTOMER TRANSACTION SUMMARY =====");

        System.out.printf("%-15s | %-18s | %-30s%n",
                "Customer ID", "Total Amount", "Item Breakdown");

        System.out.println("---------------------------------------------------------------");

        for (int i = 0; i < count; i++) {

            int index = order[i];

            System.out.printf("%-15s | $%-17.2f | [$%.2f, $%.2f, $%.2f]%n",
                    customerIds[index],
                    transactionAmounts[index],
                    itemDetails[index][0],
                    itemDetails[index][1],
                    itemDetails[index][2]);
        }

        scanner.close();
    }
}