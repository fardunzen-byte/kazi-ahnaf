import java.util.Scanner;

public class ArrayInsertDelete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[10];
        int n = 5;
        System.out.println("Enter 5 elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        // Insertion
        System.out.print("Enter position: ");
        int pos = sc.nextInt();

        System.out.print("Enter value: ");
        int value = sc.nextInt();
        for (int i = n; i >= pos; i--) {
            a[i] = a[i - 1];
        }
        a[pos - 1] = value;
        n++;
        System.out.println("After Insertion:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        // Deletion
        System.out.print("\nEnter delete position: ");
        pos = sc.nextInt();

        for (int i = pos - 1; i < n - 1; i++) {
            a[i] = a[i + 1];
        }
        n--;
        System.out.println("After Deletion:");

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}
