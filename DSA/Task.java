import java.time.LocalDate ;
public class Task {
    String taskId;
    String name;
    String description;
    LocalDate dueDate;
    String priority;

    public Task(String taskId, String name, String description, LocalDate dueDate, String priority) {
        this.taskId = taskId;
        this.name = name;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId=taskId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name=name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description=description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate=dueDate;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority=priority;
    }

    public String toString(){
        return "Id:"+taskId+" Name:"+name+" DueDate:"+dueDate+" Description:"+description+" Priority:"+priority;
    }
}

