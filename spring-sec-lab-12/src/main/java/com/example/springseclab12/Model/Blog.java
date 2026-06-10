package com.example.springseclab12.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Blog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 3, message = "Title must be at least 3 characters")
    @Column(columnDefinition = "varchar(50) not null")
    private String title;

    @NotEmpty(message = "Body cannot be empty")
    @Size(min = 10, message = "Body must be at least 10 characters")
    @Column(columnDefinition = "varchar(500) not null")
    private String body;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @JsonIgnore
    private User user;
}