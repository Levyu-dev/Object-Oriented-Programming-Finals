
package student;

import java.io.Serializable;
import java.time.LocalDate;

public class AssignmentRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    private String assignmentName;
    private LocalDate dueDate;
    private LocalDate completedDate;

    public AssignmentRecord(String assignmentName, LocalDate dueDate) {
        this.assignmentName = assignmentName;
        this.dueDate = dueDate;
        this.completedDate = null;
    }

    public void completeAssignment() {
        if (completedDate == null) {
            completedDate = LocalDate.now();
        }
    }

    public String getStatus() {

        if (completedDate != null) {
            return "COMPLETED";
        }

        if (LocalDate.now().isAfter(dueDate)) {
            return "OVERDUE";
        }

        return "PENDING";
    }

    public String getAssignmentName() {
        return assignmentName;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getCompletedDate() {
        return completedDate;
    }
}
