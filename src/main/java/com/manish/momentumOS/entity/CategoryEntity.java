package com.manish.momentumOS.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name="categories")
public class CategoryEntity extends BaseEntity {



    @NotBlank(message = "Category name is required")
    @Size(max=100)
    @Column(nullable = false,unique = true, length = 100)
    private String name;

    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false )
    private UserEntity user;

    @Column(name = "description",length = 500)
    private String description;

    @Column(length = 30)
    private String color;

    @Column(length = 100)
    private String icon;

    @Column(nullable = false)
    private Boolean status = true;



}
