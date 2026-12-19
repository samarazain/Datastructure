package Queue;

public class Testing {
    public static void main(String[] args) {

        PrintJobQueue<PrintJob> queue = new PrintJobQueue<>();

        // TEST 1: Empty Queue
        System.out.println("TEST 1: Empty Queue");

        System.out.println("Size: " + queue.size());
        System.out.println("Is Empty: " + queue.isEmpty());
        System.out.println("Dequeue: " + queue.dequeue());


        // TEST 2: Enqueue Four Jobs
        System.out.println("\nTEST 2: Enqueue Four Jobs");

        queue.enqueue(new PrintJob("Sumaya", "Assignment.docx", 5));
        queue.enqueue(new PrintJob("Zakariye", "Report.pdf", 3));
        queue.enqueue(new PrintJob("Suheyb", "Presentation.pptx", 8));
        queue.enqueue(new PrintJob("Saamiya", "Notes.docx", 2));

        System.out.println("Size: " + queue.size());
        System.out.println("Is Full: " + queue.isFull());
        System.out.println("Capacity: " + queue.getCapacity());


        // TEST 3: Dequeue Twice
        System.out.println("\nTEST 3: Remove Two Jobs");

        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());

        System.out.println("Size: " + queue.size());


        // TEST 4: Circular Wrap-Around
        System.out.println("\nTEST 4: Circular Wrap-Around");

        queue.enqueue(new PrintJob("Hodan", "Project.pdf", 6));
        queue.enqueue(new PrintJob("Abdi", "CV.docx", 1));

        System.out.println("Front: " + queue.getFront());
        System.out.println("Rear: " + queue.getRear());
        System.out.println("Size: " + queue.size());


        // TEST 5: Capacity Expansion
        System.out.println("\nTEST 5: Capacity Expansion");

        queue.enqueue(new PrintJob("Maryan", "LabReport.pdf", 4));

        System.out.println("Capacity: " + queue.getCapacity());
        System.out.println("Size: " + queue.size());

        System.out.println("Waiting Jobs:");
        queue.displayAll();


        // TEST 6: Remove All Jobs
        System.out.println("\nTEST 6: Remove All Jobs");

        while (!queue.isEmpty()) {
            System.out.println("Removed: " + queue.dequeue());
        }

        System.out.println("Size: " + queue.size());
        System.out.println("Is Empty: " + queue.isEmpty());


        // TEST 7: Expansion Preserves FIFO
        System.out.println("\nTEST 7: Expansion Preserves FIFO");

        PrintJobQueue<PrintJob> testQueue = new PrintJobQueue<>();

        testQueue.enqueue(new PrintJob("Ali", "File1.pdf", 2));
        testQueue.enqueue(new PrintJob("Aisha", "File2.docx", 4));

        System.out.println("Before Expansion:");
        testQueue.displayAll();

        testQueue.expandCapacity();

        System.out.println("After Expansion:");
        System.out.println("Capacity: " + testQueue.getCapacity());
        System.out.println("Size: " + testQueue.size());

        testQueue.displayAll();
    }
}
