package vn.iostar.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor @Builder
public class Role {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable=false)
    private String name;
}