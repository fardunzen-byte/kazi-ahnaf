import java.util.Scanner;
public class QueueOperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q[] = new int[5];
        int front = 0, rear = -1;
        // Insertion
        System.out.println("Enter 5 elements:");
        for (int i = 0; i < 5; i++) {
            q[++rear] = sc.nextInt();
        }
        System.out.println("Queue elements:");

        for (int i = front; i <= rear; i++) {
            System.out.print(q[i] + " ");
        }
        // Deletion
        System.out.println("\nDeleted element: " + q[front]);
        front++;
        System.out.println("Queue after deletion:");
        for (int i = front; i <= rear; i++) {
            System.out.print(q[i] + " ");
        }

        sc.close();
    }
}