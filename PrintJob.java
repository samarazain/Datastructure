package Queue;

public class PrintJob {
    private static int nextId = 101;

    private String jobId;
    private String studentName;
    private String documentName;
    private int pages;

    public PrintJob(String studentName, String documentName, int pages) {

        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name is required");
        }

        if (documentName == null || documentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Document name is required");
        }

        if (pages <= 0) {
            throw new IllegalArgumentException("Pages must be positive");
        }

        jobId = "J" + nextId++;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String toString() {
        return "Job ID: " + jobId +
                " Student: " + studentName +
                " Document: " + documentName +
                " Pages: " + pages;
    }
}
