package lk.ijse.cmjd.researchtracker.milestone;

import jakarta.persistence.*;
import lk.ijse.cmjd.researchtracker.project.Project;
import lk.ijse.cmjd.researchtracker.user.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Milestone {
    @Id
    private String id;
    @ManyToOne
    private Project project;
    private String title;
    private String description;
    private LocalDate dueDate;
    private Boolean isCompleted;
    @ManyToOne
    private User createdBy;
}