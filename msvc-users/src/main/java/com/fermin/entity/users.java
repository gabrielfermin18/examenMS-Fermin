package com.fermin.entity;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor  @AllArgsConstructor @Builder
public class users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String dni;
    private String nombres;
    private String apellidos;
    private Date nacimiento;
    @Transient
    private int port;
}
