public class Main {
    public static void main(String[] args) {

        System.out.println("Array Queue ");
        queue aq = new queue(5);
        aq.enqueue(10);
        aq.enqueue(20);
        System.out.println("Front element: " + aq.peek());
        System.out.println("Dequeued: " + aq.dequeue());

        System.out.println("\n Linked Queue ");
        LinkedQueue lq = new LinkedQueue();
        lq.enqueue(100);
        lq.enqueue(200);
        System.out.println("Front element: " + lq.peek());
        System.out.println("Dequeued: " + lq.dequeue());
    }
}
