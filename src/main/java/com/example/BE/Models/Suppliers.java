package com.example.BE.Models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "be_suppliers")
public class Suppliers {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "supplier_id")
    private UUID supplierId;
    private String firstName;
    private String middleName;
    private String lastName;
    private String supplierCode;
    private String nationality;
    private String gender;
    private String physicalAddress;
    private String fromWhere;
        private String phoneNumber;
    private String dob;
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "login_id",referencedColumnName = "login_id")
    private Login login;
}
