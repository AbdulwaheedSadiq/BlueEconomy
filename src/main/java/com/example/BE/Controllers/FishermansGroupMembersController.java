package com.example.BE.Controllers;

import com.example.BE.Models.FishermansGroupMembers;
import com.example.BE.Services.FishermansGroupMembersServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/FishermansGroupMembers")
public class FishermansGroupMembersController {
    private FishermansGroupMembersServices fishermansGroupMembersServices;

    @Autowired
    public FishermansGroupMembersController(FishermansGroupMembersServices fishermansGroupMembersServices) {
        this.fishermansGroupMembersServices = fishermansGroupMembersServices;
    }

    @PostMapping("/insertFishermansGroupMembers")
    public ResponseEntity<FishermansGroupMembers> insertFishermansGroupMembers(@RequestBody FishermansGroupMembers fishermansGroupMembers){
        FishermansGroupMembers fs = fishermansGroupMembersServices.insertFishermansGroupMembers(fishermansGroupMembers);
        return new ResponseEntity<>(fs, HttpStatus.CREATED);
    }

    @GetMapping("/findAllFishermansGroupMembers")
    public ResponseEntity<List<FishermansGroupMembers>> findAllFishermansGroupMembers(){
        List<FishermansGroupMembers> fs = fishermansGroupMembersServices.selectAllFishermansGroupMembers();
        return new ResponseEntity<>(fs,HttpStatus.ACCEPTED);
    }
//
//    @GetMapping("/findFishermansGroupMembersById/{id}")
//    public ResponseEntity<FishermansGroupMembers> findFishermansGroupMembersById(@PathVariable UUID id){
//        FishermansGroupMembers fs = fishermansGroupMembersServices.findFishermansGroupMembersById(id);
//        return new ResponseEntity<>(fs,HttpStatus.ACCEPTED);
//    }

    @PutMapping("/updateFishermansGroupMembers")
    public ResponseEntity<FishermansGroupMembers> updateFishermansGroupMembers(@RequestBody FishermansGroupMembers fs){
        FishermansGroupMembers fs1 = fishermansGroupMembersServices.UpdateFishermansGroupMembers(fs);
        return new ResponseEntity<>(fs1,HttpStatus.OK);
    }

    @DeleteMapping("/deleteFishermansGroupMembersById/{id}")
    public ResponseEntity<?> deleteFishermansGroupMembersById(@PathVariable UUID id){
        fishermansGroupMembersServices.deleteFishermansGroupMembersId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
