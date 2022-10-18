package com.example.BE.Controllers;

import com.example.BE.Models.Payments;
import com.example.BE.Request.PaymentRequest;
import com.example.BE.Services.PaymentsServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/Payments")
public class PaymentsController {
    private PaymentsServices paymentsServices;

    @Autowired
    public PaymentsController(PaymentsServices paymentsServices) {
        this.paymentsServices = paymentsServices;
    }


    @PostMapping("/insertPayments")
    public ResponseEntity<Payments> insertPayments(@RequestBody Payments p){
        Payments p1 = paymentsServices.insertPayments(p);
        return new ResponseEntity<>(p1, HttpStatus.CREATED);
    }

    @GetMapping("/findAllPayments")
    public ResponseEntity<List<Payments>> findAllPayments(){
        List<Payments> p = paymentsServices.selectAllPayments();
        return new ResponseEntity<>(p,HttpStatus.ACCEPTED);
    }

//    @GetMapping("/findLoanBoatByLoanBoatId/{id}")
//    public ResponseEntity<Boats> findLoanBoatByLoanBoatId(@PathVariable UUID id){
//        LoanBoat boats = loanBoatServices.findLoanBoatByLoanBoatId(id);
//        return new ResponseEntity<>(boats,HttpStatus.ACCEPTED);
//    }

    @PutMapping("/updatePayments")
    public ResponseEntity<?> UpdatePaymentsById(@RequestBody PaymentRequest paymentRequest){
      paymentsServices.UpdatePaymentsById(paymentRequest);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/deletePaymentsByPaymentsId/{id}")
    public ResponseEntity<?> deletePaymentsById(@PathVariable UUID id){
        paymentsServices.deletePaymentsByPaymentsId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
