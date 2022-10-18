package com.example.BE.Controllers;


import com.example.BE.Models.FishermansGroup;
import com.example.BE.Services.FishermansGroupServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/FishermansGroup")
public class FishermansGroupController {
    private FishermansGroupServices fishermansGroupServices;

    private final Path root = Paths.get("C:\\Users\\User\\Desktop\\BLUEconomy\\BE\\Documents");

    @Autowired
    public FishermansGroupController(FishermansGroupServices fishermansGroupServices) {
        this.fishermansGroupServices = fishermansGroupServices;
    }

    @PostMapping("/insertFishermansGroup")
    public ResponseEntity<FishermansGroup> insertFishermansGroup(@RequestBody FishermansGroup fishermansGroup) {
        FishermansGroup fs = fishermansGroupServices.insertFishermansGroup(fishermansGroup);
        return new ResponseEntity<>(fs, HttpStatus.CREATED);
    }


//    @PostMapping("/insertFishermansGroup")
//    public ResponseEntity<FishermansGroup> insertFishermansGroup(@ModelAttribute FishermansGroup fishermansGroup,@RequestBody MultipartFile groupAttachmentFile) throws IOException {
//        String attachmentName = StringUtils.cleanPath(groupAttachmentFile.getOriginalFilename());
//
//        fishermansGroup.setGroupAttachment("/BE/Documents/"+attachmentName);
//
//        Files.copy(groupAttachmentFile.getInputStream(),this.root.resolve(attachmentName),StandardCopyOption.REPLACE_EXISTING);
//        FishermansGroup fs = fishermansGroupServices.insertFishermansGroup(fishermansGroup);
//        return new ResponseEntity<>(fs, HttpStatus.CREATED);
//    }

    @GetMapping("/findAllFishermansGroup")
    public ResponseEntity<List<FishermansGroup>> findAllFishermansGroup(){
        List<FishermansGroup> fs = fishermansGroupServices.selectAllFishermansGroup();
        return new ResponseEntity<>(fs,HttpStatus.ACCEPTED);
    }

    @GetMapping("/findFishermansGroupById/{id}")
    public ResponseEntity<FishermansGroup> findFishermansGroupById(@PathVariable UUID id){
        FishermansGroup fs = fishermansGroupServices.findFishermansGroupMembersId(id);
        return new ResponseEntity<>(fs,HttpStatus.ACCEPTED);
    }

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
