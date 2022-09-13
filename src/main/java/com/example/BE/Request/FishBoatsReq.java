package com.example.BE.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FishBoatsReq {
    private String engineSerialNumber;
    private String gpsSerialNumber;
    private String lifeJacketNumber;
    private String boatLength;
    private String type;
    private Integer numberOfAnchor;
    private Integer numberOfRope;
    private String numberOfTraps;
}
