package Module11;

    class program2 {
        private int[] queue;
        private int front;
        private int rear;
        private int size;

        // Constructor
        public program2(int capacity) {
            queue = new int[capacity];
            front = 0;
            rear = -1;
            size = 0;
        }

        // Enqueue operation
        public void enqueue(int item) {
            if (size == queue.length) {
                System.out.println("Queue is full. Cannot enqueue " + item);
                return;
            }
            rear = (rear + 1) % queue.length;
            queue[rear] = item;
            size++;
            System.out.println(item + " enqueued to queue");
        }

        // Dequeue operation
        public int dequeue() {
            if (size == 0) {
                System.out.println("Queue is empty. Cannot dequeue");
                return -1;
            }
            int item = queue[front];
            front = (front + 1) % queue.length;
            size--;
            System.out.println(item + " dequeued from queue");
            return item;
        }

        // Display queue elements
        public void display() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return;
            }
            System.out.print("Queue elements: ");
            for (int i = 0; i < size; i++) {
                System.out.print(queue[(front + i) % queue.length] + " ");
            }
            System.out.println();
        }

        // Main method
        public static void main(String[] args) {
            program2 q = new program2(5); // capacity = 5

            q.enqueue(10);
            q.enqueue(20);
            q.enqueue(30);
            q.display();

            q.dequeue();
            q.display();

            q.enqueue(40);
            q.enqueue(50);
            q.enqueue(60); // This will show "Queue is full"
            q.display();
        }
}
