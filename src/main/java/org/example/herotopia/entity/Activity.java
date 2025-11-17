package org.example.herotopia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
@Entity
@Table(name = "activities")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Activity {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long activityId;
    private String title;
    private Date startDate;
    private ActivityType type;
    private String location;
    private String description;
}
