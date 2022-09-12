package com.example.BE.Services;

import com.example.BE.ExceptionsHandling.findFishBoatsByFishBoatIdNotFoundException;
import com.example.BE.Models.Boats;
import com.example.BE.Models.FishBoats;
import com.example.BE.Repos.BoatsRepos;
import com.example.BE.Repos.FishBoatsRepos;
import com.example.BE.Request.FishBoatsReq;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class FishBoatsServices {
    private FishBoatsRepos fishBoatsRepos;
    private BoatServices boatServices;
    private BoatsRepos boatsRepos;

    @Autowired
    public FishBoatsServices(FishBoatsRepos fishBoatsRepos, BoatServices boatServices, BoatsRepos boatsRepos) {
        this.fishBoatsRepos = fishBoatsRepos;
        this.boatServices = boatServices;
        this.boatsRepos = boatsRepos;
    }

    public FishBoats insertFishBoats(FishBoatsReq fishBoatsR){

        Boats bt = new Boats();
        bt.setBoatLength(fishBoatsR.getBoatLength());
        bt.setEngineSerialNumber(fishBoatsR.getEngineSerialNumber());
        bt.setGpsSerialNumber(fishBoatsR.getGpsSerialNumber());
        bt.setLifeJacketNumber(fishBoatsR.getLifeJacketNumber());
        bt.setNumberOfAnchor(fishBoatsR.getNumberOfAnchor());
        bt.setNumberOfRope(fishBoatsR.getNumberOfRope());
        bt.setType("fish");
        boatsRepos.save(bt);

        FishBoats fs = new FishBoats();
        fs.setBoats(bt);
        return fishBoatsRepos.save(fs);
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
