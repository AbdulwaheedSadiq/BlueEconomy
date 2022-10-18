package com.example.BE.Controllers;

import com.example.BE.Models.Suppliers;
import com.example.BE.Services.SuppliersServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.mail.MessagingException;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/Suppliers")
public class SuppliersController {
    private SuppliersServices suppliersServices;

    @Autowired
    public SuppliersController(SuppliersServices suppliersServices) {
        this.suppliersServices = suppliersServices;
    }

    @PostMapping("/insertSuppliers")
    public ResponseEntity<Suppliers> insertSuppliers(@RequestBody Suppliers suppliers) throws MessagingException, UnsupportedEncodingException {
        Suppliers suppliers1 = suppliersServices.insertSuppliers(suppliers);
        return new ResponseEntity<>(suppliers1, HttpStatus.CREATED);
    }

    @GetMapping("/findAllSuppliers")
    public ResponseEntity<List<Suppliers>> findAllSuppliers(){
        List<Suppliers> suppliers = suppliersServices.selectAllSuppliers();
        return new ResponseEntity<>(suppliers,HttpStatus.ACCEPTED);
    }

    @GetMapping("/findSuppliersById/{id}")
    public ResponseEntity<Suppliers> findSuppliersById(@PathVariable UUID id){
        Suppliers suppliers = suppliersServices.findSuppliersBySuppliersId(id);
        return new ResponseEntity<>(suppliers,HttpStatus.ACCEPTED);
    }

    @PutMapping("/updateSuppliers")
    public ResponseEntity<Suppliers> updateSuppliers(@RequestBody Suppliers suppliers){
        Suppliers suppliers1 = suppliersServices.UpdatesSuppliers(suppliers);
        return new ResponseEntity<>(suppliers1,HttpStatus.OK);
    }

    @DeleteMapping("/deleteSuppliersById/{id}")
    public ResponseEntity<?> deleteSuppliersById(@PathVariable UUID id){
        suppliersServices.findSuppliersBySuppliersId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
