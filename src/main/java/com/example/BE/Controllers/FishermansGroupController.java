package com.example.BE.Controllers;


import com.example.BE.Models.FishermansGroup;
import com.example.BE.Services.FishermansGroupServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/FishermansGroup")
public class FishermansGroupController {
    private FishermansGroupServices fishermansGroupServices;

    @Autowired
    public FishermansGroupController(FishermansGroupServices fishermansGroupServices) {
        this.fishermansGroupServices = fishermansGroupServices;
    }

    @PostMapping("/insertFishermansGroup")
    public ResponseEntity<FishermansGroup> insertFishermansGroup(@RequestBody FishermansGroup fishermansGroup){
        FishermansGroup fs = fishermansGroupServices.insertFishermansGroup(fishermansGroup);
        return new ResponseEntity<>(fs, HttpStatus.CREATED);
    }

    @GetMapping("/findAllFishermansGroup")
    public ResponseEntity<List<FishermansGroup>> findAllFishermansGroup(){
        List<FishermansGroup> fs = fishermansGroupServices.selectAllFishermansGroup();
        return new ResponseEntity<>(fs,HttpStatus.ACCEPTED);
    }
//
//    @GetMapping("/findFishermansGroupById/{id}")
//    public ResponseEntity<FishermansGroup> findFishermansGroupById(@PathVariable UUID id){
//        FishermansGroup fs = fishermansGroupServices.findFishermansGroupById(id);
//        return new ResponseEntity<>(fs,HttpStatus.ACCEPTED);
//    }

    @PutMapping("/updateFishermansGroup")
    public ResponseEntity<FishermansGroup> updateFishermansGroup(@RequestBody FishermansGroup fs){
        FishermansGroup fs1 = fishermansGroupServices.UpdateFishermansGroup(fs);
        return new ResponseEntity<>(fs1,HttpStatus.OK);
    }

    @DeleteMapping("/deleteFishermansGroupById/{id}")
    public ResponseEntity<?> deleteFishermansGroupById(@PathVariable UUID id){
        fishermansGroupServices.deleteFishermansGroupId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
