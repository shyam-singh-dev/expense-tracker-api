package com.tracker.expense_tracker.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true) 
    private String name;

    //ONE Category has Many Expenses

    @OneToMany(mappedBy = "category",fetch = FetchType.LAZY)
    @JsonManagedReference(value = "category-expenses")
    private List<Expense> expenses = new ArrayList<>();

    private String description;

}
