import java.util.Scanner;

class ArrayToolkit {

    private int[] arr;
    private int size;

    // Constructor
    public ArrayToolkit(int capacity) {
        arr = new int[capacity];
        size = 0;
    }

    public void insert(int position, int value) {

        if (size == arr.length) {
            System.out.println("Array is full!");
            return;
        }

        if (position < 0 || position > size) {
            System.out.println("Invalid position!");
            return;
        }

        
        for (int i = size; i > position; i--) {
            arr[i] = arr[i - 1];
        }

        arr[position] = value;
        size++;

        System.out.println("Element inserted successfully.");
    }

    
    public void delete(int position) {

        if (size == 0) {
            System.out.println("Array is empty!");
            return;
        }

        if (position < 0 || position >= size) {
            System.out.println("Invalid position!");
            return;
        }

        for (int i = position; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        size--;

        System.out.println("Element deleted successfully.");
    }

    
    public void update(int position, int value) {

        if (position < 0 || position >= size) {
            System.out.println("Invalid position!");
            return;
        }

        arr[position] = value;

        System.out.println("Element updated successfully.");
    }

    
    public void search(int value) {

        for (int i = 0; i < size; i++) {

            if (arr[i] == value) {
                System.out.println("Element found at index: " + i);
                return;
            }
        }

        System.out.println("Element not found.");
    }

    public void reverse() {

        int left = 0;
        int right = size - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        System.out.println("Array reversed successfully.");
    }

    public void maximum() {

        if (size == 0) {
            System.out.println("Array is empty!");
            return;
        }

        int max = arr[0];

        for (int i = 1; i < size; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum element: " + max);
    }

    public void minimum() {

        if (size == 0) {
            System.out.println("Array is empty!");
            return;
        }

        int min = arr[0];

        for (int i = 1; i < size; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Minimum element: " + min);
    }


    public void display() {

        if (size == 0) {
            System.out.println("Array is empty!");
            return;
        }

        System.out.print("Array: ");

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }
}


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array capacity: ");
        int capacity = sc.nextInt();

        ArrayToolkit array = new ArrayToolkit(capacity);

        while (true) {

            System.out.println("\n===== ARRAY OPERATIONS TOOLKIT =====");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Update");
            System.out.println("4. Search");
            System.out.println("5. Reverse");
            System.out.println("6. Maximum");
            System.out.println("7. Minimum");
            System.out.println("8. Display");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter position: ");
                    int insertPosition = sc.nextInt();

                    System.out.print("Enter value: ");
                    int insertValue = sc.nextInt();

                    array.insert(insertPosition, insertValue);
                    break;

                case 2:
                    System.out.print("Enter position: ");
                    int deletePosition = sc.nextInt();

                    array.delete(deletePosition);
                    break;

                case 3:
                    System.out.print("Enter position: ");
                    int updatePosition = sc.nextInt();

                    System.out.print("Enter new value: ");
                    int updateValue = sc.nextInt();

                    array.update(updatePosition, updateValue);
                    break;

                case 4:
                    System.out.print("Enter value to search: ");
                    int searchValue = sc.nextInt();

                    array.search(searchValue);
                    break;

                case 5:
                    array.reverse();
                    break;

                case 6:
                    array.maximum();
                    break;

                case 7:
                    array.minimum();
                    break;

                case 8:
                    array.display();
                    break;

                case 9:
                    System.out.println("Thank you for using Array Operations Toolkit!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}