package com.example.BE.Controllers;

import com.example.BE.Models.Boats;
import com.example.BE.Models.Suppliers;
import com.example.BE.Services.BoatServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/Boats")
public class BoatsController {
    private BoatServices boatServices;

    @Autowired
    public BoatsController(BoatServices boatServices) {
        this.boatServices = boatServices;
    }

    @PostMapping("/insertBoats")
    public ResponseEntity<Boats> insertBoats(@RequestBody Boats boats){
        Boats boats1 = boatServices.insertMwaniBoats(boats);
        return new ResponseEntity<>(boats1, HttpStatus.CREATED);
    }

    @GetMapping("/findAllBoats")
    public ResponseEntity<List<Boats>> findAllBoats(){
        List<Boats> boats = boatServices.selectAllBoats();
        return new ResponseEntity<>(boats,HttpStatus.ACCEPTED);
    }

    @GetMapping("/findBoatsById/{id}")
    public ResponseEntity<Boats> findBoatsById(@PathVariable UUID id){
        Boats boats = boatServices.findBoatsByBoatId(id);
        return new ResponseEntity<>(boats,HttpStatus.ACCEPTED);
    }

    @PutMapping("/updateBoats")
    public ResponseEntity<Boats> updateBoats(@RequestBody Boats boats){
        Boats boats1 = boatServices.UpdateBoats(boats);
        return new ResponseEntity<>(boats1,HttpStatus.OK);
    }

    @DeleteMapping("/deleteBoatsById/{id}")
    public ResponseEntity<?> deleteBoatsById(@PathVariable UUID id){
        boatServices.deleteBoatsByBoatId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
