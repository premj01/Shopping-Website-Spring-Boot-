package com.ecomerse.ecomerse.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;
    private String name;
    private String brand;
    @Column(columnDefinition = "varchar(2000)")
    private String description;
    private String category;
//    @Column(columnDefinition = "DATETIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING , pattern = "dd-MM-yyyy")
    @Column(columnDefinition = "DATETIME")
    private Date releasedate;
    @Column(columnDefinition = "boolean default false")
    private boolean productAvailable;
    private int stockQuantity;
    private BigDecimal price;

    private String filename;
    private String filetype;
    @Lob
    private byte[] filedata;


    public Product(String productNotFound) {
        this.description = productNotFound;
    }
    public String toString(){
        return  "name " +name + "\tbrand " + brand  + "\tavailability : " + productAvailable ;
    }
}


