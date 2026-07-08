package com.Matrimony_Management_System_Backend.entities;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "profileinterests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProfileInterest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "from_customer_id")
    @JsonIgnoreProperties({"password"})
    private Customer fromCustomer;

    @ManyToOne
    @JoinColumn(name = "to_customer_id")
    @JsonIgnoreProperties({"password"})
    private Customer toCustomer;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}	