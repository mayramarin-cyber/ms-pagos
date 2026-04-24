package com.libros.ms.pagos.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "pagos")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class pagos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long idOrden;
    private Double monto;
    private String metodoPago;
    private String estado;
    private LocalDateTime fechaPago;
}

