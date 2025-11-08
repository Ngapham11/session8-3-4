package com.ra.session8.model;

import lombok.*;

import javax.persistence.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "books")
@Builder
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;
    @Column(name = "book_title",columnDefinition = "varchar(100)")
    private String bookTitle;
    @Column(name = "book_author",columnDefinition = "varchar(100)")
    private String bookAuthor;
    @Column(name = "book_price")
    private Double bookPrice;
    @ManyToOne
    @JoinColumn(name = "catalog_id")
    private Category category;
}
