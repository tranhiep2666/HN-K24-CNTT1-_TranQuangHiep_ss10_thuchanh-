package org.example.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TaskItem {
    private String id;
    @NotBlank(message = "Ten cong viec khong duoc de trong")
    @Size(min = 5, message = "Ten cong viec phai co it nhat 5 ky tu")
    private String title;
    @NotNull(message = "Deadline khong duoc de trong")
    @Future(message = "Deadline phai la mot ngay trong tuong lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline;
    @NotBlank(message = "Priority khong duoc de trong")
    @Pattern(regexp = "Low|Medium|High", message = "Priority phai la Low, Medium hoac High")
    private String priority;

    public TaskItem() {
    }
    public TaskItem(String id, String title, LocalDate deadline, String priority) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public LocalDate getDeadline() {
        return deadline;
    }
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
}
