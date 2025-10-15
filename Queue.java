public class Queue {
    int front;
    int rear;
    int capacity;
    int queueArr[];

    // Constructor
    Queue(int size) {
        capacity = size;
        front = 0;
        rear = -1;
        queueArr = new int[size];
    }

    // queue is full
    boolean isFull() {
        return rear + 1 == capacity;
    }

    // queue is empty
    boolean isEmpty() {
        return front > rear;
    }

    // Add element to queue
    void enQueue(int x) {
        if (isFull()) {
            System.out.println("The Queue is Full");
        } else {
            rear++;
            queueArr[rear] = x;
            System.out.println("Inserting " + x);
        }
    }

    // Remove element from queue
    void deQueue() {
        if (isEmpty()) {
            System.out.println("The Queue is Empty");
        } else {
            System.out.println("Removing " + queueArr[front]);
            front++;
        }
    }

    // Print all elements in queue
    void printQueue() {
        if (isEmpty()) {
            System.out.println("The Queue is Empty");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queueArr[i] + " ");
            }
            System.out.println(); // new line
        }
    }

    // Main method
    public static void main(String[] args) {
        Queue myQueue = new Queue(5);

        myQueue.enQueue(10);
        myQueue.enQueue(20);
        myQueue.enQueue(30);
        myQueue.enQueue(40);
        myQueue.enQueue(50);
        myQueue.enQueue(60); // Will show "The Queue is Full"
        myQueue.deQueue();
        myQueue.deQueue();

        myQueue.printQueue(); // Should print: 30 40 50
    }
}
