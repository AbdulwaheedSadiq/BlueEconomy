package com.example.BE.Services;

import com.example.BE.ExceptionsHandling.findFishBoatsByFishBoatIdNotFoundException;
import com.example.BE.Models.FishBoats;
import com.example.BE.Repos.FishBoatsRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class FishBoatsServices {
    private FishBoatsRepos fishBoatsRepos;

    @Autowired
    public FishBoatsServices(FishBoatsRepos fishBoatsRepos) {
        this.fishBoatsRepos = fishBoatsRepos;
    }

    public FishBoats insertFishBoats(FishBoats fishBoats){
        return fishBoatsRepos.save(fishBoats);
    }

    public List<FishBoats> selectAllFishBoats(){
        return fishBoatsRepos.findAll();
    }

    public FishBoats findFishBoatsByFishBoatId(UUID id){
        return fishBoatsRepos.findFishBoatsByFishboatsId(id).orElseThrow(()-> new findFishBoatsByFishBoatIdNotFoundException("The FishBoat Information are not found"));
    }

    @Transactional
    public FishBoats UpdateFishBoats(FishBoats fishBoats){
        return fishBoatsRepos.save(fishBoats);
    }

    public void deleteFishBoatsByFishBoatId(UUID id){
        fishBoatsRepos.deleteFishBoatsByFishboatsId(id);
    }
}
