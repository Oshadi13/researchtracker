package lk.ijse.cmjd.researchtracker.document;

import jakarta.persistence.*;
import lk.ijse.cmjd.researchtracker.project.Project;
import lk.ijse.cmjd.researchtracker.user.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Document {
    @Id
    private String id;
    @ManyToOne
    private Project project;
    private String title;
    private String description;
    private String urlOrPath;
    @ManyToOne
    private User uploadedBy;
    private LocalDateTime uploadedAt;
}