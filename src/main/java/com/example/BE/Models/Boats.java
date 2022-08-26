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
@Table(name = "be_boats")
public class Boats {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "boat_id")
    private UUID boatId;
    private String engineSerialNumber;
    private String gpsSerialNumber;
    private String lifeJacketNumber;
    private String boatLength;
    private long numberOfAnchor;
    private long numberOfRope;
    private String supplierName;
    private String region;
    private String district;
    private String island;


}
