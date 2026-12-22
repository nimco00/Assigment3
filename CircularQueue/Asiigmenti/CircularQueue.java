package Asiigmenti;

import java.util.Scanner;

public class CircularQueue {
    int[] queue;
    int front, rear, capacity;

    // Constructor
    CircularQueue(int size) {
        capacity = size;
        queue = new int[capacity];
        front = -1;
        rear = -1;
    }

    // Check if queue is empty
    boolean isEmpty() {
        return front == -1;
    }

    // Check if queue is full
    boolean isFull() {
        return (rear + 1) % capacity == front;
    }

    // Check duplicate values
    boolean isDuplicate(int value) {
        if (isEmpty()) {
            return false;
        }

        int i = front;

        while (true) {
            if (queue[i] == value) {
                return true;
            }

            if (i == rear) {
                break;
            }

            i = (i + 1) % capacity;
        }

        return false;
    }

    // Insert element (Enqueue)
    void enqueue(int value) {

        if (isFull()) {
            System.out.println("Error: Queue is full!");
            return;
        }

        if (isDuplicate(value)) {
            System.out.println("Error: Duplicate value is not allowed!");
            return;
        }

        if (isEmpty()) {
            front = 0;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;

        System.out.println("Element inserted successfully.");
    }

    // Remove element (Dequeue)
    void dequeue() {

        if (isEmpty()) {
            System.out.println("Error: Queue is empty!");
            return;
        }

        System.out.println("Deleted element: " + queue[front]);

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
    }

    // Display elements
    void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.print("Queue elements: ");

        int i = front;

        while (true) {
            System.out.print(queue[i] + " ");

            if (i == rear) {
                break;
            }

            i = (i + 1) % capacity;
        }

        System.out.println();
    }

    // Search element
    void search(int value) {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        int i = front;

        while (true) {

            if (queue[i] == value) {
                System.out.println("Element found!");
                return;
            }

            if (i == rear) {
                break;
            }

            i = (i + 1) % capacity;
        }

        System.out.println("Element not found!");
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the capacity of queue: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Invalid capacity!");
            input.close();
            return;
        }

        CircularQueue cq = new CircularQueue(size);

        int choice;
        int value;

        do {

            System.out.println("===== CIRCULAR QUEUE MENU =====");
            System.out.println("1. Insert (Enqueue)");
            System.out.println("2. Delete (Dequeue)");
            System.out.println("3. Display Queue");
            System.out.println("4. Search Element");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value to insert: ");
                    value = input.nextInt();
                    cq.enqueue(value);
                    break;

                case 2:
                    cq.dequeue();
                    break;

                case 3:
                    cq.display();
                    break;

                case 4:
                    System.out.print("Enter value to search: ");
                    value = input.nextInt();
                    cq.search(value);
                    break;

                case 5:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        input.close();
    }
}
