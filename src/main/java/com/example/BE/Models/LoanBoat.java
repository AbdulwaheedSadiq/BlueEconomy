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
@Table(name = "be_loanBoat")
public class LoanBoat {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "loanBoat_id")
    private UUID loanBoatId;
    private String attachments;
    private String boatCodeNumberGenerated;
    private String status;
    private String date;
    private String CreditCost;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "fishermansGroup_id",referencedColumnName = "fishermansGroup_id")
    private FishermansGroup fishermansGroup;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "fistboat_id",referencedColumnName = "fistboat_id")
    private FishBoats fishBoats;
}
