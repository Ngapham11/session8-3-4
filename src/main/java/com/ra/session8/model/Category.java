package com.ra.session8.model;

import lombok.*;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Category")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "catalog_id")
    private long catalogId;
    @Column(name ="catalog_name",columnDefinition = "varchar(100)",nullable = false,unique = true)
    private String catalogName;
    @Column(name = "catalog_description",columnDefinition ="text" )
    private String catalogDescription;
    @Column(name = "catalog_status")
    private boolean catalogStatus;
    @OneToMany(mappedBy = "category")
 private List<Book> books;
}
