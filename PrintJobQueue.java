package Queue;

    public class PrintJobQueue<T> {

        private T[] jobs;
        private int front;
        private int rear;
        private int size;
        private int capacity;

        @SuppressWarnings("unchecked")
        public PrintJobQueue() {
            capacity = 4;
            jobs = (T[]) new Object[capacity];
            front = 0;
            rear = -1;
            size = 0;
        }

        public void enqueue(T job) {

            if (isFull()) {
                expandCapacity();
            }

            rear = (rear + 1) % capacity;
            jobs[rear] = job;
            size++;
        }

        @SuppressWarnings("unchecked")
        public void expandCapacity() {

            int newCapacity = capacity * 2;
            T[] newJobs = (T[]) new Object[newCapacity];

            for (int i = 0; i < size; i++) {
                newJobs[i] = jobs[(front + i) % capacity];
            }

            jobs = newJobs;
            capacity = newCapacity;
            front = 0;
            rear = size - 1;
        }

        public T dequeue() {

            if (isEmpty()) {
                return null;
            }

            T removedJob = jobs[front];
            jobs[front] = null;

            front = (front + 1) % capacity;
            size--;

            return removedJob;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == capacity;
        }

        public int size() {
            return size;
        }

        public void displayAll() {

            if (isEmpty()) {
                System.out.println("Queue is empty.");
                return;
            }

            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;
                System.out.println(jobs[index]);
            }
        }

        public int getCapacity() {
            return capacity;
        }

        public int getFront() {
            return front;
        }

        public int getRear() {
            return rear;
        }
}
