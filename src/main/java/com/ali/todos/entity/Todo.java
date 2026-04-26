package com.ali.todos.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Table(name = "todos")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Todo extends BaseEntity {
    private String title;
    private String description;
    private  int priority;
    private boolean complete;
}
