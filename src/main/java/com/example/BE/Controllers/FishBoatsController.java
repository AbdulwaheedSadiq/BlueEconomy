package com.example.BE.Controllers;

import com.example.BE.Models.FishBoats;
import com.example.BE.Models.Suppliers;
import com.example.BE.Request.FishBoatsReq;
import com.example.BE.Services.FishBoatsServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/FishBoats")
public class FishBoatsController {
    private FishBoatsServices fishBoatsServices;

    @Autowired
    public FishBoatsController(FishBoatsServices fishBoatsServices) {
        this.fishBoatsServices = fishBoatsServices;
    }

    @PostMapping("/insertFishBoats")
    public ResponseEntity<FishBoats> insertFishBoats(@RequestBody FishBoatsReq fishBoatsR){
        FishBoats fishBoats1 = fishBoatsServices.insertFishBoats(fishBoatsR);
        return new ResponseEntity<>(fishBoats1, HttpStatus.CREATED);
    }

    @GetMapping("/findAllFishBoats")
    public ResponseEntity<List<FishBoats>> findAllFishBoats(){
        List<FishBoats> fishBoats = fishBoatsServices.selectAllFishBoats();
        return new ResponseEntity<>(fishBoats,HttpStatus.ACCEPTED);
    }

    @GetMapping("/findFishBoatsById/{id}")
    public ResponseEntity<FishBoats> findFishBoatsById(@PathVariable UUID id){
        FishBoats fishBoats =fishBoatsServices.findFishBoatsByFishBoatId(id);
        return new ResponseEntity<>(fishBoats,HttpStatus.ACCEPTED);
    }

    @PutMapping("/updateFishBoats")
    public ResponseEntity<FishBoats> updateFishBoats(@RequestBody FishBoats fishBoats){
        FishBoats fishBoats1 = fishBoatsServices.UpdateFishBoats(fishBoats);
        return new ResponseEntity<>(fishBoats1,HttpStatus.OK);
    }

    @DeleteMapping("/deleteFishBoatsById/{id}")
    public ResponseEntity<?> deleteFishBoatsById(@PathVariable UUID id){
        fishBoatsServices.deleteFishBoatsByFishBoatId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
