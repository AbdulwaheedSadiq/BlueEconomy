package com.example.BE.Services;

import com.example.BE.ExceptionsHandling.findBoatsByBoatIdNotFoundException;
import com.example.BE.Models.Boats;
import com.example.BE.Models.FishBoats;
import com.example.BE.Repos.BoatsRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class BoatServices {
    private BoatsRepos boatsRepos;
    private FishBoats fishBoats;

    @Autowired
    public BoatServices(BoatsRepos boatsRepos) {
        this.boatsRepos = boatsRepos;
    }

    public Boats insertMwaniBoats(Boats boats){
        boats.setType("mwani");
        return boatsRepos.save(boats);
    }

//    public Boats insertBoats(Boats boats){
//        return boatsRepos.save(boats);
//    }




    public List<Boats> selectAllBoats(){
        return boatsRepos.findAll();
    }

    public Boats findBoatsByBoatId(UUID id){
        return boatsRepos.findBoatsByBoatId(id).orElseThrow(()-> new findBoatsByBoatIdNotFoundException("The Boat Information are not found"));
    }

    @Transactional
    public Boats UpdateBoats(Boats boats){
        return boatsRepos.save(boats);
    }

    public void deleteBoatsByBoatId(UUID id){
        boatsRepos.deleteBoatsByBoatId(id);
    }
}
