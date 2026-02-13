package com.mitocode.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

/*@EqualsAndHashCode
@ToString
@Getter
@Setter*/
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
//@Table(name = "tbl_patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idPatient;

    @Column(nullable = false, length = 70) //, name = "nombre")
    private String firstName; //camelCase | lowerCamelCase | UpperCamelCase | BD: snake_case

    @Column(nullable = false, length = 70)
    private String lastName;

    @Column(nullable = false, length = 8)
    private String dni;

    @Column(length = 150)
    private String address;

    @Column(nullable = false, length = 9)
    private String phone;

    @Column(nullable = false, length = 55)
    private String email;
}
