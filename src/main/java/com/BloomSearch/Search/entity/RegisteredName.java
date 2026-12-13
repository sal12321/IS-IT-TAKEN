package com.BloomSearch.Search.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@Entity
@AllArgsConstructor
@Table(name = "registered_names")
public class RegisteredName {

    @Id
    @Column(nullable = false)
    private String username;

}
