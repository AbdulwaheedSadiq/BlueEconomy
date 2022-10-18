package com.example.BE.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FishBoatsReq {
    private String sneb;
    private String sneg;
    private String lifeJacket;
    private String boatLength;
    private String type;
    private Integer boatPrice;
    private Integer noOfAnchor;
    private Integer noOfRope;
    private String noOfTraps;
}
