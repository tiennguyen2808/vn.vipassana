package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;


@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "Client")
@NoArgsConstructor
@Data
public class Client extends BaseEntity {
    private static final long serialVersionUID = 1L;
    
    @Column
    private String uuid;
    @Column
    private String secret;
}
