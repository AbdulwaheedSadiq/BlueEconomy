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
    private String type;
    @Column(name = "boat_value",nullable = true)
    private Integer cost;
    @Column(name = "number_of_anchor",nullable = true)
    private Integer numberOfAnchor;
    @Column(name = "number_of_rope",nullable = true)
    private Integer numberOfRope;
    private String status;


}
