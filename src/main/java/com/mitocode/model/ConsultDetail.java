package com.mitocode.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ConsultDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idDetail;

    @ManyToOne
    @JoinColumn(name = "id_consult", nullable = false, foreignKey = @ForeignKey(name = "fk_detail_consult"))
    private Consult consult;

    @Column(nullable = false, length = 70)
    private String diagnosis;

    @Column(nullable = false, length = 150)
    private String treatment;

    //Consult
    //id_consult (PK) | id_patient | id_medic | id_user | num_consult | consult_date
    //1          | 1          | 7        | 1       | C01         | 2026-02-11T10:00:00

    //Consult_Detail
    //id_detail | id_consult (FK) | diagnosis | treatment
    //1         | 1          | Gripe     | Paracetamol
    //2         | 1          | Dolor de cabeza | Ibuprofeno
    //3         | 1          | Fiebre    | Acetaminofén
}
