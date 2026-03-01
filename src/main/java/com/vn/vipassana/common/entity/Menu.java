package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;


@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "Menu")
@NoArgsConstructor
@Data
public class Menu extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column
    private String name;
    @Column
    private String description;
}
