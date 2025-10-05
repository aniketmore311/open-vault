package com.aniketmore.openvault.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "secrets")
@Data
@NoArgsConstructor
public class Secret {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name")
    private String name;
    
    @Lob
    @Column(name = "dek")
    private byte[] dek;
    
    @Lob
    @Column(name = "value")
    private byte[] value;
}