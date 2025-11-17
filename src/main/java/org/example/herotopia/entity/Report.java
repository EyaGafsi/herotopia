package org.example.herotopia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
@Entity
@Table(name = "reports")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Report {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long reportId;
    private String reason;
    private Date date;
    private ReportStatus status;
    @ManyToOne
    private User reporter;
    @ManyToOne
    private User reported;
    @ManyToOne
    private Message reportedMessage;

}
