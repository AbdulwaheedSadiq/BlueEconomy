package com.example.BE.Services;

import com.example.BE.ExceptionsHandling.findFishermansGroupMembersByfishermansGroupIdNotFoundException;
import com.example.BE.Models.FishermansGroup;
import com.example.BE.Repos.FishermansGroupRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class FishermansGroupServices {
    private FishermansGroupRepos fishermansGroupRepos;

    @Autowired
    public FishermansGroupServices(FishermansGroupRepos fishermansGroupRepos) {
        this.fishermansGroupRepos = fishermansGroupRepos;
    }

    public FishermansGroup insertFishermansGroup(FishermansGroup fishermansGroup){
        return fishermansGroupRepos.save(fishermansGroup);
    }

    public List<FishermansGroup> selectAllFishermansGroup(){
        return fishermansGroupRepos.findAll();
    }

    public FishermansGroup findFishermansGroupMembersId(UUID id){
        return fishermansGroupRepos.findFishermansGroupMembersByfishermansGroupId(id).orElseThrow(()-> new findFishermansGroupMembersByfishermansGroupIdNotFoundException("The FishermansGroupMembers Information are not found"));
    }

    @Transactional
    public FishermansGroup UpdateFishermansGroup(FishermansGroup fishermansGroup){
        return fishermansGroupRepos.save(fishermansGroup);
    }

    public void deleteFishermansGroupId(UUID id){
        fishermansGroupRepos.deleteFishermansGroupByFishermansGroupId(id);
    }
}
