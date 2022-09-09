package com.example.BE.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileReequest {
    private String regimeCategory;

    private String excemptionType;

    private String subExcemptionType;

    private String typeOfTax;

    private String lawsAndRegulation;

    private String sector;

    private String projectName;

    private String projectLocation;

    private String locatedRegion;

    private String projectRegistrationNumber;

    private String bpraRegistrationNumber;

    private String listOfItems;

    private String localSupplierItems;

    private String comments;

    private String approvedBy;

    private String status;
}
