package org.example.herotopia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "initiatives")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Initiative {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long initiativeId;
    private String name;

    private InitiativeType type;

    private String description;

    private String location;

    private Date date;
    @ManyToMany(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    @JoinTable(name = "intiative_users", joinColumns = @JoinColumn(name = "initiative_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id"))
    private Set<User> participants = new HashSet<>();
}
