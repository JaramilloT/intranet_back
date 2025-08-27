package com.intranet.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "birthdays")
@Getter
@Setter
public class Birthday {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "person_name", nullable = false)
    private String personName;

    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(name = "description")
    private String description;
}
