public class queue {
    int[] queueArray;
    int front;
    int rear;
    int capacity;
    int size;

    public queue(int capacity) {
        this.capacity = capacity;
        queueArray = new int[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full" + value);
            return;
        }
        queueArray[rear % capacity] = value;
        rear++;
        size++;
        System.out.println("Inserted: " + value);
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        int fData = queueArray[front % capacity];
        front++;
        size--;
        return fData;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return queueArray[front % capacity];
    }

}
