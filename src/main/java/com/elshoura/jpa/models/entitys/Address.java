package com.elshoura.jpa.models.entitys;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "addresses")
public class Address {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = false)
    private String continent;
    @Column(nullable = false)
    private String country;
    @Column(nullable = false, unique = false)
    private String governance;
    @Column(nullable = false, unique = false)
    private String city;
    @Column(nullable = false)
    private String street;
    @Column(name = "building_number", nullable = false)
    private int buildingNumber;
    @Column(name = "floor_number", nullable = false)
    private int floorNumber;
    @Column(name = "apartment_number", nullable = false)
    private int apartmentNumber;


    @OneToMany(mappedBy = "address", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonBackReference
    private List<Student> student;
}

