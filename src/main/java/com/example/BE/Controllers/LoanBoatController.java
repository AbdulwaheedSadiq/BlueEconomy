package com.example.BE.Controllers;

import com.example.BE.Models.LoanBoat;
import com.example.BE.Services.LoanBoatServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
@CrossOrigin
@RestController
@RequestMapping("/LoanBoat")
public class LoanBoatController {
private LoanBoatServices loanBoatServices;

@Autowired
    public LoanBoatController(LoanBoatServices loanBoatServices) {
        this.loanBoatServices = loanBoatServices;
    }

//    @PostMapping("/insertLoanBoats")
//    public ResponseEntity<LoanBoat> insertBoats(@RequestBody LoanBoat boats){
//        LoanBoat boats1 = loanBoatServices.insertLoanBoat(boats);
//        return new ResponseEntity<>(boats1, HttpStatus.CREATED);
//    }

    @PostMapping("/insertLoanBoats")
    public ResponseEntity<String> insertBoats(@RequestBody LoanBoat boats){
       String boats1 = loanBoatServices.insertLoanBoat(boats);
        return new ResponseEntity<>(boats1, HttpStatus.CREATED);
    }

    @GetMapping("/findAllLoanBoat")
    public ResponseEntity<List<LoanBoat>> findAllLoanBoat(){
        List<LoanBoat> boats = loanBoatServices.selectAllLoanBoat();
        return new ResponseEntity<>(boats,HttpStatus.ACCEPTED);
    }

//    @GetMapping("/findLoanBoatByLoanBoatId/{id}")
//    public ResponseEntity<Boats> findLoanBoatByLoanBoatId(@PathVariable UUID id){
//        LoanBoat boats = loanBoatServices.findLoanBoatByLoanBoatId(id);
//        return new ResponseEntity<>(boats,HttpStatus.ACCEPTED);
//    }

    @PutMapping("/updateLoanBoat")
    public ResponseEntity<LoanBoat> updateLoanBoat(@RequestBody LoanBoat boats){
        LoanBoat boats1 = loanBoatServices.UpdateLoanBoat(boats);
        return new ResponseEntity<>(boats1,HttpStatus.OK);
    }

    @DeleteMapping("/deleteLoanBoatByLoanBoatId/{id}")
    public ResponseEntity<?> deleteLoanBoatById(@PathVariable UUID id){
        loanBoatServices.deleteLoanBoatByLoanBoatId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
