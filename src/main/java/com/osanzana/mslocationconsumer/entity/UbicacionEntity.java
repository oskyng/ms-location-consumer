package com.osanzana.mslocationconsumer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "UBICACION")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class UbicacionEntity {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "ubicacion_seq"
    )
    @SequenceGenerator(
            name = "ubicacion_seq",
            sequenceName = "SEQ_UBICACION",
            allocationSize = 1
    )
    @Column(name = "ID_UBICACION")
    private Long id;
    @ManyToOne
    @JoinColumn(name = "ID_VEHICULO")
    private VehiculoEntity vehiculo;
    @Column(name = "LATITUD")
    private Double latitud;
    @Column(name = "LONGITUD")
    private Double longitud;
    @Column(name = "FECHA")
    private LocalDateTime fecha;
}
