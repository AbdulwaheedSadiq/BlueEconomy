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
@Table(name = "be_payments")
public class Payments {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "payments_id")
    private UUID paymentsId;
    private String status;
    private Integer ammountCredited;
    private Integer ammountDebited;
    private String paidBy;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "fishermansGroup_id",referencedColumnName = "fishermansGroup_id")
    private FishermansGroup fishermansGroup1;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "loanBoat_id",referencedColumnName = "loanBoat_id")
    private LoanBoat loanBoat1;

}
