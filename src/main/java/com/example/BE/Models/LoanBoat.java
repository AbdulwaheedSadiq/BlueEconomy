package com.example.BE.Models;

import io.swagger.v3.oas.annotations.Parameters;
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
    @Column(nullable = true)
    private Integer creditCost;
    private String hiredBy;
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = true)
    private int myNumber;
//    @GeneratedValue
//    @GenericGenerator(name = "sequence_generator",
//            strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
//            parameters = {
//            @org.hibernate.annotations.Parameter(name = "sequence_name", value = "reader_sequence"),
//                    @org.hibernate.annotations.Parameter(name = "initial_value", value = "10"),
//                    @org.hibernate.annotations.Parameter(name = "increment_size",value = "1")
//    })
//    private long myNumber;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "fishermansGroup_id",referencedColumnName = "fishermansGroup_id")
    private FishermansGroup fishermansGroup;

    @OneToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "boat_id",referencedColumnName = "boat_id")
    private Boats Boats;
}
